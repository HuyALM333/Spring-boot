package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Payment;
import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.service.PaymentService;
import com.example.My_projectDEMO.service.CheckoutService;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private CheckoutService checkoutService;

    @Value("${payment.timeout.minutes:15}")
    private int paymentTimeoutMinutes;

    @Value("${payment.banking.account.number}")
    private String bankAccountNumber;

    @Value("${payment.banking.account.name}")
    private String bankAccountName;

    @Value("${payment.banking.bank.name}")
    private String bankName;

    @Value("${payment.banking.bank.code}")
    private String bankCode;

    @Value("${payment.vietqr.template:compact2}")
    private String vietQrTemplate;

    @Value("${payment.app.base.url:http://localhost:8081}")
    private String baseUrl;

    // Webhook configuration - Cấu hình API key từ banking service (Casso, VietQR callback, etc.)
    @Value("${payment.webhook.enabled:false}")
    private boolean webhookEnabled;

    @Value("${payment.webhook.secret:}")
    private String webhookSecret;

    @Value("${payment.webhook.verify.signature:false}")
    private boolean verifySignature;

    private final DecimalFormat currencyFormat = new DecimalFormat("#,###");

    // Trang chờ thanh toán với đầy đủ thông tin QR và chuyển khoản
    @GetMapping("/waiting")
    public String paymentWaiting(@RequestParam Long orderId, Model model, RedirectAttributes redirectAttributes) {
        try {
            Order order = checkoutService.getOrderById(orderId).orElse(null);
            Payment payment = paymentService.getPaymentByOrderId(orderId).orElse(null);

            if (order == null || payment == null) {
                model.addAttribute("errorMessage", "Không tìm thấy đơn hàng hoặc thông tin thanh toán!");
                return "payment_error";
            }

            // Thời gian timeout
            long timeoutSeconds = paymentTimeoutMinutes * 60;
            long elapsedSeconds = getElapsedSeconds(payment);
            long remainingSeconds = Math.max(0, timeoutSeconds - elapsedSeconds);

            // Auto expire nếu hết thời gian
            if (remainingSeconds <= 0 && payment.getStatus() != Payment.PaymentStatus.SUCCESS) {
                paymentService.updatePaymentStatus(orderId, Payment.PaymentStatus.FAILED, "EXPIRED");
                checkoutService.updateOrderStatus(orderId, Order.OrderStatus.CANCELLED);
                model.addAttribute("paymentExpired", true);
            }

            // Tạo mã giao dịch unique
            String transactionCode = "DH" + orderId + "T" + System.currentTimeMillis();
            String paymentNote = "DH " + order.getOrderNumber() + " - " +
                    DateTimeFormatter.ofPattern("dd/MM HH:mm").format(LocalDateTime.now());

            // Thông tin payment cơ bản
            model.addAttribute("order", order);
            model.addAttribute("payment", payment);
            model.addAttribute("remainingSeconds", remainingSeconds);
            model.addAttribute("transactionCode", transactionCode);
            model.addAttribute("paymentNote", paymentNote);

            // ƯU TIÊN GIÁ ĐÃ GIẢM từ Order (là giá cuối cùng chính xác)
            double totalAmount = order.getTotalAmount() != null ? order.getTotalAmount() : 0.0; // Giá cuối cùng đã giảm
            double discountAmount = order.getDiscountAmount() != null ? order.getDiscountAmount() : 0.0;
            double totalBeforeDiscount = totalAmount + discountAmount; // Giá trước khi giảm

            System.out.println("=== PAYMENT WAITING PRICE DEBUG ===");
            System.out.println("Order ID: " + order.getId());
            System.out.println("Order.totalAmount (SHOULD BE FINAL PRICE): " + order.getTotalAmount());
            System.out.println("Order.discountAmount: " + order.getDiscountAmount());
            System.out.println("Order.coupon: " + (order.getCoupon() != null ? order.getCoupon().getCode() : "null"));
            System.out.println("Calculated totalAmount (for display): " + totalAmount);
            System.out.println("Calculated discountAmount: " + discountAmount);
            System.out.println("Calculated totalBeforeDiscount: " + totalBeforeDiscount);
            System.out.println("Has coupon flag: " + (order.getCoupon() != null && discountAmount > 0));

            model.addAttribute("totalAmount", totalAmount);
            model.addAttribute("totalAmountFormatted", currencyFormat.format((long) totalAmount));
            model.addAttribute("discountAmount", discountAmount);
            model.addAttribute("discountAmountFormatted", currencyFormat.format((long) discountAmount));
            model.addAttribute("totalBeforeDiscount", totalBeforeDiscount);
            model.addAttribute("totalBeforeDiscountFormatted", currencyFormat.format((long) totalBeforeDiscount));
            model.addAttribute("hasCoupon", order.getCoupon() != null && discountAmount > 0);
            if (order.getCoupon() != null) {
                model.addAttribute("couponCode", order.getCoupon().getCode());
            }

            // Thông tin Banking
            model.addAttribute("bankAccountNumber", bankAccountNumber);
            model.addAttribute("bankAccountName", bankAccountName);
            model.addAttribute("bankName", bankName);
            model.addAttribute("bankCode", bankCode);

            // Tạo VietQR URL với giá cuối cùng (đã giảm)
            String bankingQrUrl = generateVietQR(totalAmount, transactionCode, paymentNote);

            model.addAttribute("bankingQrUrl", bankingQrUrl);

            // Payment method được chọn
            model.addAttribute("selectedMethod", order.getPaymentMethod().name());

            return "payment_waiting";
        } catch (Exception e) {
            log.error("Payment waiting error: {}", e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/orders";
        }
    }

    // API kiểm tra trạng thái thanh toán
    @GetMapping("/status/{orderId}")
    @ResponseBody
    public String getPaymentStatus(@PathVariable Long orderId) {
        try {
            Payment payment = paymentService.getPaymentByOrderId(orderId).orElse(null);
            if (payment == null)
                return "{\"status\":\"NOT_FOUND\"}";

            // Kiểm tra expiry tự động
            long remainingSeconds = (paymentTimeoutMinutes * 60) - getElapsedSeconds(payment);
            if (remainingSeconds <= 0 && payment.getStatus() != Payment.PaymentStatus.SUCCESS) {
                paymentService.updatePaymentStatus(orderId, Payment.PaymentStatus.FAILED, "EXPIRED");
                checkoutService.updateOrderStatus(orderId, Order.OrderStatus.CANCELLED);
                return "{\"status\":\"EXPIRED\"}";
            }

            return "{\"status\":\"" + payment.getStatus() + "\",\"remaining\":" + remainingSeconds + "}";
        } catch (Exception e) {
            return "{\"status\":\"ERROR\",\"message\":\"" + e.getMessage() + "\"}";
        }
    }

    /**
     * API xác nhận thanh toán - Dùng khi đã nhận được tiền chuyển khoản thực tế
     * Có thể gọi từ:
     * 1. Webhook từ banking API (Casso, VietQR callback, etc.)
     * 2. Admin xác nhận thủ công sau khi check sao kê
     * 3. Mock payment (chỉ dùng trong môi trường test)
     */
    @PostMapping("/confirm/{orderId}")
    @ResponseBody
    public String confirmPayment(@PathVariable Long orderId, 
                                @RequestParam(required = false) String transactionId,
                                @RequestParam(required = false) String verifyMethod,
                                HttpSession session) {
        try {
            Order order = checkoutService.getOrderById(orderId).orElse(null);
            if (order == null) {
                return "{\"status\":\"error\",\"message\":\"Order not found\"}";
            }

            // Log thông tin xác nhận
            log.info("Payment confirmation: orderId={}, transactionId={}, verifyMethod={}", 
                    orderId, transactionId, verifyMethod);

            // 1. Cập nhật payment thành công với transaction ID
            paymentService.mockPaymentSuccess(orderId); // TODO: Thêm transactionId vào database

            // 2. CHỈ KHI THANH TOÁN THÀNH CÔNG: Confirm order + Trừ kho + Xóa cart + Ghi log coupon
            checkoutService.updateOrderStatus(orderId, Order.OrderStatus.CONFIRMED);
            checkoutService.updateStockAfterPayment(orderId);
            checkoutService.removeProcessedItemsFromCart(session,
                    order.getUser() != null ? order.getUser().getId() : null, order.getItems());

            // Ghi log sử dụng coupon (nếu có)
            checkoutService.logCouponUsageForOrder(order);

            // Xóa thông tin coupon khỏi session sau khi đã sử dụng
            session.removeAttribute("appliedCouponCode");
            session.removeAttribute("couponDiscount");
            session.removeAttribute("couponId");

            log.info("Payment confirmed successfully: orderId={}", orderId);
            return "{\"status\":\"success\",\"redirect\":\"/payment/success?orderId=" + orderId + "\"}";
        } catch (Exception e) {
            log.error("Payment confirmation error: {}", e.getMessage());
            return "{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}";
        }
    }

    // Mock thanh toán thành công - CHỈ DÙNG CHO TEST
    @PostMapping("/mock/success/{orderId}")
    @ResponseBody
    public String mockPaymentSuccess(@PathVariable Long orderId, HttpSession session) {
        // Gọi API confirm với verify method là "MOCK"
        return confirmPayment(orderId, "MOCK-" + System.currentTimeMillis(), "MOCK_TEST", session);
    }

    /**
     * API từ chối thanh toán - Dùng khi:
     * 1. Kiểm tra sao kê không thấy giao dịch
     * 2. Số tiền chuyển không đúng
     * 3. Admin từ chối thanh toán
     */
    @PostMapping("/reject/{orderId}")
    @ResponseBody
    public String rejectPayment(@PathVariable Long orderId, @RequestParam(required = false) String reason) {
        try {
            Order order = checkoutService.getOrderById(orderId).orElse(null);
            if (order == null) {
                return "{\"status\":\"error\",\"message\":\"Order not found\"}";
            }

            log.info("Payment rejected: orderId={}, reason={}", orderId, reason);

            // 1. Cập nhật payment thất bại với lý do
            paymentService.mockPaymentFailed(orderId); // TODO: Thêm reason vào database

            // 2. Hủy order (KHÔNG trừ kho, KHÔNG xóa cart - user có thể đặt lại)
            checkoutService.updateOrderStatus(orderId, Order.OrderStatus.CANCELLED);

            log.info("Payment rejected successfully: orderId={}", orderId);
            return "{\"status\":\"failed\",\"redirect\":\"/payment/failed?orderId=" + orderId + "\"}";
        } catch (Exception e) {
            log.error("Payment rejection error: {}", e.getMessage());
            return "{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}";
        }
    }

    // Mock thanh toán thất bại - CHỈ DÙNG CHO TEST
    @PostMapping("/mock/failed/{orderId}")
    @ResponseBody
    public String mockPaymentFailed(@PathVariable Long orderId) {
        // Gọi API reject với reason là "MOCK_TEST"
        return rejectPayment(orderId, "MOCK_TEST");
    }

    /**
     * ==================== WEBHOOK ENDPOINT - NHẬN TỪ NGÂN HÀNG THỰC ====================
     * Endpoint này nhận callback từ banking API như Casso, VietQR, hoặc các dịch vụ tương tự
     * 
     * CÁCH SỬ DỤNG:
     * 1. Cấu hình webhook URL này trong dashboard của banking service: 
     *    https://yourdomain.com/payment/webhook/banking
     * 
     * 2. Cập nhật application.properties:
     *    payment.webhook.enabled=true
     *    payment.webhook.secret=YOUR_SECRET_KEY_FROM_BANKING_SERVICE
     *    payment.webhook.verify.signature=true
     * 
     * 3. Khi khách hàng chuyển khoản, ngân hàng sẽ tự động gọi API này
     * 
     * FORMAT DATA NHẬN VỀ (Casso standard):
     * {
     *   "id": 123456,
     *   "tid": "FT21334XXXXX",
     *   "description": "DH DH001 - 03/12 14:30",
     *   "amount": 500000,
     *   "cusum_balance": 10000000,
     *   "when": "2021-12-03 14:30:00",
     *   "bank_sub_acc_id": "123"
     * }
     */
    @PostMapping("/webhook/banking")
    @ResponseBody
    public String bankingWebhook(@RequestBody Map<String, Object> payload,
                                 @RequestHeader(value = "X-Signature", required = false) String signature,
                                 HttpSession session) {
        try {
            log.info("=== BANKING WEBHOOK RECEIVED ===");
            log.info("Payload: {}", payload);
            log.info("Signature: {}", signature);

            // 1. Kiểm tra webhook có được bật không
            if (!webhookEnabled) {
                log.warn("Webhook is disabled. Enable it in application.properties");
                return "{\"status\":\"error\",\"message\":\"Webhook disabled\"}";
            }

            // 2. Verify signature (nếu bật)
            if (verifySignature && !verifyWebhookSignature(payload, signature)) {
                log.error("Invalid webhook signature!");
                return "{\"status\":\"error\",\"message\":\"Invalid signature\"}";
            }

            // 3. Parse dữ liệu từ webhook (Casso format)
            String transactionId = payload.get("tid") != null ? payload.get("tid").toString() : "";
            String description = payload.get("description") != null ? payload.get("description").toString() : "";
            Object amountObj = payload.get("amount");
            double amount = 0;
            
            if (amountObj instanceof Number) {
                amount = ((Number) amountObj).doubleValue();
            } else if (amountObj instanceof String) {
                try {
                    amount = Double.parseDouble((String) amountObj);
                } catch (NumberFormatException e) {
                    log.error("Invalid amount format: {}", amountObj);
                }
            }

            log.info("Transaction ID: {}", transactionId);
            log.info("Description: {}", description);
            log.info("Amount: {}", amount);

            // 4. Tìm order number từ description (format: "DH DH001 - 03/12 14:30")
            String orderNumber = extractOrderNumber(description);
            if (orderNumber == null || orderNumber.isEmpty()) {
                log.error("Cannot extract order number from description: {}", description);
                return "{\"status\":\"error\",\"message\":\"Invalid description format\"}";
            }

            log.info("Extracted order number: {}", orderNumber);

            // 5. Tìm order trong database
            Order order = checkoutService.findByOrderNumber(orderNumber);
            if (order == null) {
                log.error("Order not found: {}", orderNumber);
                return "{\"status\":\"error\",\"message\":\"Order not found\"}";
            }

            // 6. Kiểm tra số tiền có khớp không
            double expectedAmount = order.getTotalAmount() != null ? order.getTotalAmount() : 0.0;
            if (Math.abs(amount - expectedAmount) > 1000) { // Cho phép sai lệch 1000đ
                log.error("Amount mismatch! Expected: {}, Received: {}", expectedAmount, amount);
                return "{\"status\":\"error\",\"message\":\"Amount mismatch\"}";
            }

            // 7. Kiểm tra trạng thái payment hiện tại
            Payment payment = paymentService.getPaymentByOrderId(order.getId()).orElse(null);
            if (payment == null) {
                log.error("Payment not found for order: {}", order.getId());
                return "{\"status\":\"error\",\"message\":\"Payment not found\"}";
            }

            if (payment.getStatus() == Payment.PaymentStatus.SUCCESS) {
                log.info("Payment already completed: {}", order.getId());
                return "{\"status\":\"success\",\"message\":\"Payment already completed\"}";
            }

            // 8. Xác nhận thanh toán thành công
            log.info("=== CONFIRMING PAYMENT FROM WEBHOOK ===");
            String result = confirmPayment(order.getId(), transactionId, "WEBHOOK_BANKING", session);

            log.info("Webhook processing completed: {}", result);
            return result;

        } catch (Exception e) {
            log.error("Banking webhook error: {}", e.getMessage(), e);
            return "{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}";
        }
    }

    /**
     * Trích xuất order number từ description
     * Format: "DH DH001 - 03/12 14:30" -> "DH001"
     */
    private String extractOrderNumber(String description) {
        if (description == null || description.isEmpty()) {
            return null;
        }

        // Pattern: "DH DH001" hoặc "DH001" hoặc "Thanh toan don hang DH001"
        Pattern pattern = Pattern.compile("DH\\s*(DH\\d+)|DH(\\d+)");
        Matcher matcher = pattern.matcher(description);
        
        if (matcher.find()) {
            String match = matcher.group(1) != null ? matcher.group(1) : "DH" + matcher.group(2);
            return match;
        }

        return null;
    }

    /**
     * Verify webhook signature để đảm bảo request từ banking service thực sự
     * Method này sẽ được customize tùy theo banking service bạn dùng
     */
    private boolean verifyWebhookSignature(Map<String, Object> payload, String signature) {
        if (webhookSecret == null || webhookSecret.isEmpty()) {
            log.warn("Webhook secret not configured");
            return false;
        }

        if (signature == null || signature.isEmpty()) {
            log.error("Signature header missing");
            return false;
        }

        try {
            // Tạo signature từ payload + secret
            String data = payload.toString();
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKeySpec = new SecretKeySpec(webhookSecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(secretKeySpec);
            byte[] hash = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            
            // Convert to hex string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            
            String expectedSignature = hexString.toString();
            boolean isValid = expectedSignature.equals(signature);
            
            if (!isValid) {
                log.error("Signature mismatch! Expected: {}, Received: {}", expectedSignature, signature);
            }
            
            return isValid;
        } catch (Exception e) {
            log.error("Error verifying signature: {}", e.getMessage());
            return false;
        }
    }

    // Trang kết quả thanh toán thành công
    @GetMapping("/success")
    public String paymentSuccess(@RequestParam Long orderId, Model model, RedirectAttributes redirectAttributes) {
        try {
            Payment payment = paymentService.getPaymentByOrderId(orderId).orElse(null);
            if (payment == null || payment.getStatus() != Payment.PaymentStatus.SUCCESS) {
                model.addAttribute("errorMessage", "Thanh toán không hợp lệ hoặc không tìm thấy!");
                return "payment_error";
            }

            model.addAttribute("payment", payment);
            model.addAttribute("order", payment.getOrder());
            return "payment_success";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "payment_error";
        }
    }

    // Trang kết quả thanh toán thất bại
    @GetMapping("/failed")
    public String paymentFailed(@RequestParam Long orderId, Model model, RedirectAttributes redirectAttributes) {
        try {
            Payment payment = paymentService.getPaymentByOrderId(orderId).orElse(null);
            if (payment == null) {
                model.addAttribute("errorMessage", "Không tìm thấy thông tin thanh toán!");
                return "payment_error";
            }

            model.addAttribute("payment", payment);
            model.addAttribute("order", payment.getOrder());
            model.addAttribute("canRetry", true);
            return "payment_failed";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Lỗi: " + e.getMessage());
            return "payment_error";
        }
    }

    /**
     * Tạo VietQR URL theo chuẩn mới
     * Format: https://img.vietqr.io/image/{bankCode}-{accountNumber}-{template}.jpg
     *         ?amount={soTien}&addInfo={noiDung}&accountName={tenNguoiNhan}
     */
    private String generateVietQR(Double amount, String transactionCode, String paymentNote) {
        try {
            String qrUrl = String.format(
                    "https://img.vietqr.io/image/%s-%s-%s.jpg?amount=%.0f&addInfo=%s&accountName=%s",
                    bankCode,
                    bankAccountNumber,
                    vietQrTemplate,
                    amount,
                    URLEncoder.encode(paymentNote, StandardCharsets.UTF_8),
                    URLEncoder.encode(bankAccountName, StandardCharsets.UTF_8)
            );

            log.info("Generated VietQR: {}", qrUrl);
            return qrUrl;
        } catch (Exception e) {
            log.error("Error generating VietQR: {}", e.getMessage());
            return "";
        }
    }

    // Tính thời gian đã trôi qua từ lúc tạo payment
    private long getElapsedSeconds(Payment payment) {
        return (System.currentTimeMillis() / 1000) -
                payment.getCreatedAt().atZone(java.time.ZoneId.systemDefault()).toEpochSecond();
    }
}