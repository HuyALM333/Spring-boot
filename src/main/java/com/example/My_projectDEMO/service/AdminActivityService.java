package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.AdminActivity;
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.repository.AdminActivityRepository;
import com.example.My_projectDEMO.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AdminActivityService {

    @Autowired
    private AdminActivityRepository activityRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired(required = false)
    private HttpServletRequest request;

    /**
     * Ghi lại hoạt động của admin
     */
    @Transactional
    public void logActivity(String action, String entityType, Long entityId, String description) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated()) {
                String email = auth.getName();
                Optional<User> adminOpt = userRepository.findByEmail(email);

                if (adminOpt.isPresent()) {
                    User admin = adminOpt.get();

                    AdminActivity activity = new AdminActivity();
                    activity.setAdmin(admin);
                    activity.setAction(action);
                    activity.setEntityType(entityType);
                    activity.setEntityId(entityId);
                    activity.setDescription(description);
                    activity.setCreatedAt(LocalDateTime.now());

                    // Lấy IP address nếu có request
                    if (request != null) {
                        String ipAddress = getClientIP();
                        activity.setIpAddress(ipAddress);
                    }

                    activityRepository.save(activity);
                }
            }
        } catch (Exception e) {
            // Log lỗi nhưng không throw exception để không ảnh hưởng luồng chính
            System.err.println("Error logging admin activity: " + e.getMessage());
        }
    }

    /**
     * Lấy IP address của client
     */
    private String getClientIP() {
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader == null) {
            return request.getRemoteAddr();
        }
        return xfHeader.split(",")[0];
    }

    /**
     * Lấy danh sách hoạt động gần nhất
     */
    public List<AdminActivity> getRecentActivities() {
        return activityRepository.findTop20ByOrderByCreatedAtDesc();
    }

    /**
     * Lấy hoạt động theo admin
     */
    public List<AdminActivity> getActivitiesByAdmin(Long adminId) {
        return activityRepository.findByAdminIdOrderByCreatedAtDesc(adminId);
    }

    /**
     * Lấy hoạt động theo loại entity
     */
    public List<AdminActivity> getActivitiesByEntityType(String entityType) {
        return activityRepository.findByEntityTypeOrderByCreatedAtDesc(entityType);
    }

    /**
     * Đếm hoạt động hôm nay
     */
    public long countTodayActivities() {
        return activityRepository.countTodayActivities();
    }

    /**
     * Đếm hoạt động theo action
     */
    public long countByAction(String action) {
        return activityRepository.countByAction(action);
    }

    /**
     * Lấy tất cả hoạt động
     */
    public List<AdminActivity> getAllActivities() {
        return activityRepository.findAll();
    }
}
