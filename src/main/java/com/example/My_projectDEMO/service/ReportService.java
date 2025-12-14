package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportService {

    @Autowired
    private OrderRepository orderRepository;

    /**
     * Thống kê tổng quan hệ thống
     */
    public Map<String, Object> getOverviewStatistics() {
        List<Order> allOrders = orderRepository.findAll().stream()
                .filter(o -> !o.getIsDeleted())
                .collect(Collectors.toList());

        Map<String, Object> stats = new HashMap<>();
        
        // Tổng đơn hàng
        stats.put("totalOrders", allOrders.size());
        
        // Tổng doanh thu (chỉ tính đơn đã giao)
        Double totalRevenue = allOrders.stream()
                .filter(o -> o.getOrderStatus() == Order.OrderStatus.DELIVERED)
                .mapToDouble(Order::getTotalAmount)
                .sum();
        stats.put("totalRevenue", totalRevenue);
        
        // Đơn hàng theo trạng thái
        Map<String, Long> statusCount = allOrders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getOrderStatus().name(),
                        Collectors.counting()
                ));
        stats.put("statusCount", statusCount);
        
        // Tỷ lệ hủy đơn
        long cancelledCount = allOrders.stream()
                .filter(o -> o.getOrderStatus() == Order.OrderStatus.CANCELLED)
                .count();
        double cancelRate = allOrders.isEmpty() ? 0 : (double) cancelledCount / allOrders.size() * 100;
        stats.put("cancelRate", String.format("%.2f", cancelRate));
        
        // Giá trị trung bình đơn hàng
        Double avgOrderValue = allOrders.stream()
                .filter(o -> o.getOrderStatus() == Order.OrderStatus.DELIVERED)
                .mapToDouble(Order::getTotalAmount)
                .average()
                .orElse(0.0);
        stats.put("avgOrderValue", avgOrderValue);
        
        return stats;
    }

    /**
     * Thống kê doanh thu theo tháng trong năm
     */
    public Map<String, Object> getMonthlyRevenue(int year) {
        LocalDateTime startOfYear = LocalDateTime.of(year, 1, 1, 0, 0);
        LocalDateTime endOfYear = LocalDateTime.of(year, 12, 31, 23, 59);

        List<Order> orders = orderRepository.findAll().stream()
                .filter(o -> !o.getIsDeleted())
                .filter(o -> o.getOrderStatus() == Order.OrderStatus.DELIVERED)
                .filter(o -> o.getCreatedAt().isAfter(startOfYear) && o.getCreatedAt().isBefore(endOfYear))
                .collect(Collectors.toList());

        Map<String, Double> monthlyData = new LinkedHashMap<>();
        for (int month = 1; month <= 12; month++) {
            final int currentMonth = month;
            Double revenue = orders.stream()
                    .filter(o -> o.getCreatedAt().getMonthValue() == currentMonth)
                    .mapToDouble(Order::getTotalAmount)
                    .sum();
            monthlyData.put("Tháng " + month, revenue);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("year", year);
        result.put("monthlyRevenue", monthlyData);
        result.put("totalYearRevenue", monthlyData.values().stream().mapToDouble(Double::doubleValue).sum());

        return result;
    }

    /**
     * Thống kê đơn hàng theo trạng thái trong khoảng thời gian
     */
    public Map<String, Object> getOrderStatusReport(LocalDate startDate, LocalDate endDate) {
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.atTime(23, 59, 59);

        List<Order> orders = orderRepository.findAll().stream()
                .filter(o -> !o.getIsDeleted())
                .filter(o -> o.getCreatedAt().isAfter(start) && o.getCreatedAt().isBefore(end))
                .collect(Collectors.toList());

        Map<String, Object> report = new HashMap<>();
        report.put("startDate", startDate);
        report.put("endDate", endDate);
        report.put("totalOrders", orders.size());

        // Đếm theo từng trạng thái
        Map<String, Long> statusBreakdown = new LinkedHashMap<>();
        for (Order.OrderStatus status : Order.OrderStatus.values()) {
            long count = orders.stream()
                    .filter(o -> o.getOrderStatus() == status)
                    .count();
            statusBreakdown.put(status.getDescription(), count);
        }
        report.put("statusBreakdown", statusBreakdown);

        // Tính tổng doanh thu trong kỳ
        Double periodRevenue = orders.stream()
                .filter(o -> o.getOrderStatus() == Order.OrderStatus.DELIVERED)
                .mapToDouble(Order::getTotalAmount)
                .sum();
        report.put("periodRevenue", periodRevenue);

        return report;
    }

    /**
     * Top 10 khách hàng mua nhiều nhất
     */
    public List<Map<String, Object>> getTopCustomers() {
        List<Order> deliveredOrders = orderRepository.findAll().stream()
                .filter(o -> !o.getIsDeleted())
                .filter(o -> o.getOrderStatus() == Order.OrderStatus.DELIVERED)
                .filter(o -> o.getUser() != null)
                .collect(Collectors.toList());

        Map<Long, Double> customerSpending = deliveredOrders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getUser().getId(),
                        Collectors.summingDouble(Order::getTotalAmount)
                ));

        return customerSpending.entrySet().stream()
                .sorted(Map.Entry.<Long, Double>comparingByValue().reversed())
                .limit(10)
                .map(entry -> {
                    Map<String, Object> customerData = new HashMap<>();
                    Order sampleOrder = deliveredOrders.stream()
                            .filter(o -> o.getUser().getId().equals(entry.getKey()))
                            .findFirst()
                            .orElse(null);
                    
                    if (sampleOrder != null) {
                        customerData.put("customerId", entry.getKey());
                        customerData.put("customerName", sampleOrder.getUser().getFullName());
                        customerData.put("customerEmail", sampleOrder.getUser().getEmail());
                        customerData.put("totalSpent", entry.getValue());
                        customerData.put("orderCount", deliveredOrders.stream()
                                .filter(o -> o.getUser().getId().equals(entry.getKey()))
                                .count());
                    }
                    return customerData;
                })
                .collect(Collectors.toList());
    }

    /**
     * Thống kê phương thức thanh toán
     */
    public Map<String, Object> getPaymentMethodStats() {
        List<Order> completedOrders = orderRepository.findAll().stream()
                .filter(o -> !o.getIsDeleted())
                .filter(o -> o.getOrderStatus() == Order.OrderStatus.DELIVERED ||
                            o.getOrderStatus() == Order.OrderStatus.CONFIRMED)
                .collect(Collectors.toList());

        Map<String, Long> methodCount = completedOrders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getPaymentMethod().getDescription(),
                        Collectors.counting()
                ));

        Map<String, Double> methodRevenue = completedOrders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getPaymentMethod().getDescription(),
                        Collectors.summingDouble(Order::getTotalAmount)
                ));

        Map<String, Object> result = new HashMap<>();
        result.put("methodCount", methodCount);
        result.put("methodRevenue", methodRevenue);
        result.put("totalOrders", completedOrders.size());

        return result;
    }

    /**
     * Doanh thu theo tuần (4 tuần gần nhất)
     */
    public Map<String, Object> getWeeklyRevenue() {
        LocalDate today = LocalDate.now();
        List<Map<String, Object>> weeklyData = new ArrayList<>();

        for (int i = 3; i >= 0; i--) {
            LocalDate startOfWeek = today.minusWeeks(i).with(java.time.DayOfWeek.MONDAY);
            LocalDate endOfWeek = startOfWeek.plusDays(6);

            LocalDateTime start = startOfWeek.atStartOfDay();
            LocalDateTime end = endOfWeek.atTime(23, 59, 59);

            List<Order> weekOrders = orderRepository.findAll().stream()
                    .filter(o -> !o.getIsDeleted())
                    .filter(o -> o.getOrderStatus() == Order.OrderStatus.DELIVERED)
                    .filter(o -> o.getCreatedAt().isAfter(start) && o.getCreatedAt().isBefore(end))
                    .collect(Collectors.toList());

            Double weekRevenue = weekOrders.stream()
                    .mapToDouble(Order::getTotalAmount)
                    .sum();

            Map<String, Object> week = new HashMap<>();
            week.put("weekLabel", "Tuần " + (4 - i));
            week.put("startDate", startOfWeek);
            week.put("endDate", endOfWeek);
            week.put("revenue", weekRevenue);
            week.put("orderCount", weekOrders.size());

            weeklyData.add(week);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("weeklyData", weeklyData);
        return result;
    }

    /**
     * Lấy danh sách đơn hàng để xuất báo cáo
     */
    public List<Order> getOrdersForExport(LocalDate startDate, LocalDate endDate, Order.OrderStatus status) {
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.atTime(23, 59, 59);

        return orderRepository.findAll().stream()
                .filter(o -> !o.getIsDeleted())
                .filter(o -> o.getCreatedAt().isAfter(start) && o.getCreatedAt().isBefore(end))
                .filter(o -> status == null || o.getOrderStatus() == status)
                .sorted(Comparator.comparing(Order::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }
}
