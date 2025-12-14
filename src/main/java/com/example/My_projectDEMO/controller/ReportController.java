package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin/reports")
@PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERADMIN')")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * Trang báo cáo chính
     */
    @GetMapping
    public String reportsPage(Model model) {
        // Lấy thống kê tổng quan
        Map<String, Object> overview = reportService.getOverviewStatistics();
        model.addAttribute("overview", overview);

        // Thống kê tháng hiện tại
        int currentYear = LocalDate.now().getYear();
        Map<String, Object> monthlyRevenue = reportService.getMonthlyRevenue(currentYear);
        model.addAttribute("monthlyRevenue", monthlyRevenue);

        // Thống kê 4 tuần gần nhất
        Map<String, Object> weeklyRevenue = reportService.getWeeklyRevenue();
        model.addAttribute("weeklyRevenue", weeklyRevenue);

        // Top khách hàng
        List<Map<String, Object>> topCustomers = reportService.getTopCustomers();
        model.addAttribute("topCustomers", topCustomers);

        // Thống kê phương thức thanh toán
        Map<String, Object> paymentStats = reportService.getPaymentMethodStats();
        model.addAttribute("paymentStats", paymentStats);

        // Trạng thái đơn hàng cho filter
        model.addAttribute("orderStatuses", Order.OrderStatus.values());
        
        // Ngày hiện tại cho date picker
        model.addAttribute("currentDate", LocalDate.now());

        return "admin/reports";
    }

    /**
     * Xuất báo cáo CSV
     */
    @GetMapping("/export/csv")
    public ResponseEntity<byte[]> exportCSV(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String status) {

        Order.OrderStatus orderStatus = null;
        if (status != null && !status.isEmpty() && !status.equals("ALL")) {
            orderStatus = Order.OrderStatus.valueOf(status);
        }

        List<Order> orders = reportService.getOrdersForExport(startDate, endDate, orderStatus);

        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PrintWriter writer = new PrintWriter(outputStream);

            // Header với BOM cho Excel UTF-8
            writer.write("\uFEFF"); // UTF-8 BOM
            writer.println("Mã đơn hàng,Ngày tạo,Khách hàng,Email,Số điện thoại,Trạng thái,Phương thức thanh toán,Tổng tiền");

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            for (Order order : orders) {
                writer.printf("%s,%s,%s,%s,%s,%s,%s,%.2f%n",
                        order.getOrderNumber(),
                        order.getCreatedAt().format(formatter),
                        order.getCustomerName(),
                        order.getCustomerEmail(),
                        order.getCustomerPhone(),
                        order.getOrderStatus().getDescription(),
                        order.getPaymentMethod().getDescription(),
                        order.getTotalAmount()
                );
            }

            writer.flush();
            writer.close();

            String filename = String.format("BaoCao_DonHang_%s_den_%s.csv",
                    startDate.format(DateTimeFormatter.ofPattern("ddMMyyyy")),
                    endDate.format(DateTimeFormatter.ofPattern("ddMMyyyy"))
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(new MediaType("text", "csv", java.nio.charset.StandardCharsets.UTF_8));
            headers.setContentDispositionFormData("attachment", filename);

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Xuất báo cáo thống kê tổng hợp
     */
    @GetMapping("/export/summary-csv")
    public ResponseEntity<byte[]> exportSummaryCSV(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        Map<String, Object> report = reportService.getOrderStatusReport(startDate, endDate);

        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PrintWriter writer = new PrintWriter(outputStream);

            writer.write("\uFEFF"); // UTF-8 BOM
            writer.println("BÁO CÁO THỐNG KÊ ĐƠN HÀNG");
            writer.println("Từ ngày: " + startDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            writer.println("Đến ngày: " + endDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            writer.println();
            writer.println("TỔNG QUAN");
            writer.println("Tổng số đơn hàng," + report.get("totalOrders"));
            writer.println("Tổng doanh thu," + String.format("%.2f", report.get("periodRevenue")));
            writer.println();
            writer.println("CHI TIẾT THEO TRẠNG THÁI");
            writer.println("Trạng thái,Số lượng");

            @SuppressWarnings("unchecked")
            Map<String, Long> statusBreakdown = (Map<String, Long>) report.get("statusBreakdown");
            statusBreakdown.forEach((status, count) -> 
                writer.println(status + "," + count)
            );

            writer.flush();
            writer.close();

            String filename = String.format("BaoCao_TongHop_%s_den_%s.csv",
                    startDate.format(DateTimeFormatter.ofPattern("ddMMyyyy")),
                    endDate.format(DateTimeFormatter.ofPattern("ddMMyyyy"))
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(new MediaType("text", "csv", java.nio.charset.StandardCharsets.UTF_8));
            headers.setContentDispositionFormData("attachment", filename);

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
