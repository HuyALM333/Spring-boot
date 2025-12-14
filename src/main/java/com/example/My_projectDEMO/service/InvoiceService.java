package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.model.OrderItem;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;

import java.time.format.DateTimeFormatter;

@Service
public class InvoiceService {

    @Value("${payment.banking.account:0963690333}")
    private String bankAccount;

    @Value("${payment.banking.bank:VietinBank}")
    private String bankName;

    @Value("${payment.banking.accountName:TRAN XUAN HOA}")
    private String accountName;

    private static final DecimalFormat MONEY_FORMAT = new DecimalFormat("#,###");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    /**
     * Loại bỏ dấu tiếng Việt để tương thích với font Helvetica
     */
    private String removeVietnameseTones(String str) {
        if (str == null)
            return "";
        str = str.replaceAll("[àáạảãâầấậẩẫăằắặẳẵ]", "a");
        str = str.replaceAll("[ÀÁẠẢÃÂẦẤẬẨẪĂẰẮẶẲẴ]", "A");
        str = str.replaceAll("[èéẹẻẽêềếệểễ]", "e");
        str = str.replaceAll("[ÈÉẸẺẼÊỀẾỆỂỄ]", "E");
        str = str.replaceAll("[ìíịỉĩ]", "i");
        str = str.replaceAll("[ÌÍỊỈĨ]", "I");
        str = str.replaceAll("[òóọỏõôồốộổỗơờớợởỡ]", "o");
        str = str.replaceAll("[ÒÓỌỎÕÔỒỐỘỔỖƠỜỚỢỞỠ]", "O");
        str = str.replaceAll("[ùúụủũưừứựửữ]", "u");
        str = str.replaceAll("[ÙÚỤỦŨƯỪỨỰỬỮ]", "U");
        str = str.replaceAll("[ỳýỵỷỹ]", "y");
        str = str.replaceAll("[ỲÝỴỶỸ]", "Y");
        str = str.replaceAll("đ", "d");
        str = str.replaceAll("Đ", "D");
        return str;
    }

    /**
     * Tạo PDF hóa đơn cho đơn hàng
     */
    public byte[] generateInvoicePdf(Order order) throws Exception {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                float yPosition = 750;
                float margin = 50;
                float pageWidth = page.getMediaBox().getWidth();

                // ===== HEADER: LOGO + TÊN SHOP =====
                content.setFont(PDType1Font.HELVETICA_BOLD, 20);
                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText("FASHION SHOP");
                content.endText();
                yPosition -= 20;

                content.setFont(PDType1Font.HELVETICA, 10);
                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones("Dia chi: 123 Nguyen Trai, Ha Noi"));
                content.endText();
                yPosition -= 15;

                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText("SDT: 0963690333 | Email: shop@fashion.vn");
                content.endText();
                yPosition -= 30;

                // ===== TIÊU ĐỀ HÓA ĐƠN =====
                content.setFont(PDType1Font.HELVETICA_BOLD, 16);
                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones("HOA DON BAN HANG"));
                content.endText();
                yPosition -= 25;

                // ===== THÔNG TIN ĐỠN HÀNG =====
                content.setFont(PDType1Font.HELVETICA, 11);
                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones("Ma don hang: #" + order.getId()));
                content.endText();
                yPosition -= 15;

                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones("Ngay dat: "
                        + (order.getCreatedAt() != null ? order.getCreatedAt().format(DATE_FORMAT) : "N/A")));
                content.endText();
                yPosition -= 15;

                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones(
                        "Trang thai: " + (order.getOrderStatus() != null ? order.getOrderStatus() : "N/A")));
                content.endText();
                yPosition -= 25;

                // ===== THÔNG TIN KHÁCH HÀNG =====
                content.setFont(PDType1Font.HELVETICA_BOLD, 12);
                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones("THONG TIN KHACH HANG"));
                content.endText();
                yPosition -= 18;

                content.setFont(PDType1Font.HELVETICA, 10);
                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones(
                        "Ten: " + (order.getCustomerName() != null ? order.getCustomerName() : "N/A")));
                content.endText();
                yPosition -= 15;

                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText("Email: " + (order.getCustomerEmail() != null ? order.getCustomerEmail() : "N/A"));
                content.endText();
                yPosition -= 15;

                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText("SDT: " + (order.getCustomerPhone() != null ? order.getCustomerPhone() : "N/A"));
                content.endText();
                yPosition -= 15;

                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones(
                        "Dia chi: " + (order.getShippingAddress() != null ? order.getShippingAddress() : "N/A")));
                content.endText();
                yPosition -= 25;

                // ===== BẢNG SẢN PHẨM =====
                content.setFont(PDType1Font.HELVETICA_BOLD, 12);
                content.beginText();
                content.newLineAtOffset(margin, yPosition);
                content.showText(removeVietnameseTones("CHI TIET SAN PHAM"));
                content.endText();
                yPosition -= 20;

                // Vẽ header bảng
                drawTableHeader(content, margin, yPosition, pageWidth);
                yPosition -= 20;

                // Vẽ các dòng sản phẩm
                int stt = 1;
                if (order.getItems() != null && !order.getItems().isEmpty()) {
                    for (OrderItem item : order.getItems()) {
                        yPosition = drawTableRow(content, margin, yPosition, pageWidth, stt++, item);
                        yPosition -= 18;
                    }
                } else {
                    // Không có sản phẩm
                    content.setFont(PDType1Font.HELVETICA, 10);
                    content.beginText();
                    content.newLineAtOffset(margin + 100, yPosition);
                    content.showText(removeVietnameseTones("Khong co san pham"));
                    content.endText();
                    yPosition -= 18;
                }

                yPosition -= 10;

                // ===== TỔNG TIỀN =====
                float rightAlign = pageWidth - margin - 100;

                // ƯU TIÊN GIÁ ĐÃ GIẢM từ Order.totalAmount (giá cuối cùng)
                double totalAmount = order.getTotalAmount() != null ? order.getTotalAmount() : 0.0; // Giá CUỐI CÙNG (đã
                                                                                                    // giảm)
                double shippingFee = order.getShippingFee() != null ? order.getShippingFee() : 0.0;
                double discountAmount = order.getDiscountAmount() != null ? order.getDiscountAmount() : 0.0;

                // Tính subtotal (tổng tiền sản phẩm)
                double subtotal = 0.0;
                if (order.getItems() != null) {
                    for (OrderItem item : order.getItems()) {
                        subtotal += item.getSubtotal() != null ? item.getSubtotal() : 0.0;
                    }
                }

                System.out.println("=== PDF INVOICE PRICE DEBUG ===");
                System.out.println("Order ID: " + order.getId());
                System.out.println("Order.totalAmount from DB (SHOULD BE FINAL): " + order.getTotalAmount());
                System.out.println("Order.discountAmount from DB: " + order.getDiscountAmount());
                System.out
                        .println("Order.coupon: " + (order.getCoupon() != null ? order.getCoupon().getCode() : "null"));
                System.out.println("Calculated subtotal (products): " + subtotal);
                System.out.println("Calculated shipping fee: " + shippingFee);
                System.out.println("Calculated discount amount: " + discountAmount);
                System.out.println("Calculated totalAmount for PDF (FINAL): " + totalAmount);
                System.out.println("Calculated totalBeforeDiscount: " + (subtotal + shippingFee));

                content.setFont(PDType1Font.HELVETICA, 11);
                content.beginText();
                content.newLineAtOffset(rightAlign, yPosition);
                content.showText(removeVietnameseTones("Tam tinh: " + formatMoney(subtotal) + "d"));
                content.endText();
                yPosition -= 15;

                content.beginText();
                content.newLineAtOffset(rightAlign, yPosition);
                content.showText(removeVietnameseTones("Phi ship: " + formatMoney(shippingFee) + "d"));
                content.endText();
                yPosition -= 15;

                // Hiển thị giảm giá nếu có coupon
                if (discountAmount > 0 && order.getCoupon() != null) {
                    content.beginText();
                    content.newLineAtOffset(rightAlign, yPosition);
                    content.showText(removeVietnameseTones(
                            "Giam gia (" + order.getCoupon().getCode() + "): -" + formatMoney(discountAmount) + "d"));
                    content.endText();
                    yPosition -= 15;

                    // Hiển thị tổng trước giảm (gạch ngang)
                    double totalBeforeDiscount = subtotal + shippingFee; // Tổng trước khi giảm
                    content.setFont(PDType1Font.HELVETICA, 10);
                    content.beginText();
                    content.newLineAtOffset(rightAlign, yPosition);
                    content.showText(
                            removeVietnameseTones("Tong truoc giam: " + formatMoney(totalBeforeDiscount) + "d"));
                    content.endText();

                    // Vẽ gạch ngang (strikethrough)
                    content.moveTo(rightAlign, yPosition + 3);
                    content.lineTo(rightAlign + 150, yPosition + 3);
                    content.stroke();
                    yPosition -= 20;
                }

                // TỔNG CỘNG = Giá cuối cùng ĐÃ GIẢM (order.totalAmount)
                content.setFont(PDType1Font.HELVETICA_BOLD, 13);
                content.beginText();
                content.newLineAtOffset(rightAlign, yPosition);
                content.showText(removeVietnameseTones("TONG CONG: " + formatMoney(totalAmount) + "d"));
                content.endText();
                yPosition -= 30;

                // ===== QR CODE THANH TOÁN =====
                if ("BANKING".equals(order.getPaymentMethod()) && "PENDING".equals(order.getOrderStatus())) {
                    addQRCode(document, page, content, order, margin, yPosition);
                }
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        }
    }

    /**
     * Vẽ header của bảng
     */
    private void drawTableHeader(PDPageContentStream content, float x, float y, float pageWidth) throws IOException {
        content.setFont(PDType1Font.HELVETICA_BOLD, 10);

        content.beginText();
        content.newLineAtOffset(x, y);
        content.showText("STT");
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 40, y);
        content.showText(removeVietnameseTones("Ten san pham"));
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 250, y);
        content.showText("SL");
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 290, y);
        content.showText(removeVietnameseTones("Don gia"));
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 400, y);
        content.showText(removeVietnameseTones("Thanh tien"));
        content.endText();

        // Vẽ đường kẻ dưới header
        content.moveTo(x, y - 5);
        content.lineTo(pageWidth - 50, y - 5);
        content.stroke();
    }

    /**
     * Vẽ một dòng sản phẩm
     */
    private float drawTableRow(PDPageContentStream content, float x, float y, float pageWidth,
            int stt, OrderItem item) throws IOException {
        content.setFont(PDType1Font.HELVETICA, 9);

        // STT
        content.beginText();
        content.newLineAtOffset(x, y);
        content.showText(String.valueOf(stt));
        content.endText();

        // Tên sản phẩm + variant
        String productName = "N/A";
        if (item.getProduct() != null && item.getProduct().getName() != null) {
            productName = item.getProduct().getName();
            if (item.getVariantColor() != null || item.getVariantSize() != null) {
                productName += " (";
                if (item.getVariantSize() != null)
                    productName += "Size: " + item.getVariantSize();
                if (item.getVariantColor() != null) {
                    if (item.getVariantSize() != null)
                        productName += ", ";
                    productName += removeVietnameseTones("Mau: ") + item.getVariantColor();
                }
                productName += ")";
            }
        }

        content.beginText();
        content.newLineAtOffset(x + 40, y);
        content.showText(removeVietnameseTones(truncateText(productName, 30)));
        content.endText();

        // Số lượng
        content.beginText();
        content.newLineAtOffset(x + 250, y);
        content.showText(String.valueOf(item.getQuantity() != null ? item.getQuantity() : 0));
        content.endText();

        // Đơn giá
        content.beginText();
        content.newLineAtOffset(x + 290, y);
        content.showText(formatMoney(item.getUnitPrice() != null ? item.getUnitPrice() : 0.0) + "d");
        content.endText();

        // Thành tiền
        content.beginText();
        content.newLineAtOffset(x + 400, y);
        content.showText(formatMoney(item.getSubtotal() != null ? item.getSubtotal() : 0.0) + "d");
        content.endText();

        return y;
    }

    /**
     * Thêm QR code thanh toán vào PDF
     */
    private void addQRCode(PDDocument document, PDPage page, PDPageContentStream content,
            Order order, float x, float y) throws Exception {
        // Tạo QR content theo format SePay
        String qrContent = String.format(
                "https://img.vietqr.io/image/%s-%s-compact2.jpg?amount=%s&addInfo=DH%s",
                bankName.toUpperCase(),
                bankAccount,
                Math.round(order.getTotalAmount()),
                order.getId());

        // Generate QR code
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(qrContent, BarcodeFormat.QR_CODE, 150, 150);
        BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix);

        // Convert to PDF image
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(qrImage, "PNG", baos);
        PDImageXObject pdImage = PDImageXObject.createFromByteArray(document, baos.toByteArray(), "QR");

        // Vẽ QR code
        content.drawImage(pdImage, x, y - 150, 120, 120);

        // Thêm text hướng dẫn
        content.setFont(PDType1Font.HELVETICA, 9);
        content.beginText();
        content.newLineAtOffset(x + 130, y - 50);
        content.showText(removeVietnameseTones("Quet ma QR de thanh toan"));
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 130, y - 65);
        content.showText(removeVietnameseTones("Ngan hang: " + bankName));
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 130, y - 80);
        content.showText("STK: " + bankAccount);
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 130, y - 95);
        content.showText(removeVietnameseTones("Chu TK: " + accountName));
        content.endText();

        content.beginText();
        content.newLineAtOffset(x + 130, y - 110);
        content.showText(removeVietnameseTones("Noi dung: DH" + order.getId()));
        content.endText();
    }

    /**
     * Format số tiền
     */
    private String formatMoney(double amount) {
        return MONEY_FORMAT.format(amount);
    }

    /**
     * Cắt text nếu quá dài
     */
    private String truncateText(String text, int maxLength) {
        if (text.length() <= maxLength)
            return text;
        return text.substring(0, maxLength - 3) + "...";
    }
}
