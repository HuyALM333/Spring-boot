package com.example.My_projectDEMO.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.model.UserStatus;
import com.example.My_projectDEMO.model.Role;
import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Tìm user theo email
     */
    Optional<User> findByEmail(String email);

    /**
     * Kiểm tra email có tồn tại không
     */
    boolean existsByEmail(String email);

    /**
     * Tìm user theo phone
     */
    Optional<User> findByPhone(String phone);

    /**
     * Kiểm tra phone có tồn tại không
     */
    boolean existsByPhone(String phone);

    /**
     * Tìm users theo status
     */
    List<User> findByStatus(UserStatus status);

    /**
     * Tìm users theo role
     */
    List<User> findByRole(Role role);

    /**
     * Tìm users theo email verified
     */
    List<User> findByEmailVerified(boolean emailVerified);

    /**
     * Tìm kiếm user theo keyword
     */
    @Query("SELECT u FROM User u WHERE LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<User> search(@Param("keyword") String keyword);
}
