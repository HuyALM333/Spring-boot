package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Lấy tất cả review theo trạng thái (với fetch user và product)
    @Query("SELECT r FROM Review r LEFT JOIN FETCH r.user LEFT JOIN FETCH r.product LEFT JOIN FETCH r.order WHERE r.status = :status ORDER BY r.createdAt DESC")
    List<Review> findByStatusOrderByCreatedAtDesc(Review.ReviewStatus status);

    // Lấy tất cả review của một sản phẩm (đã duyệt)
    @Query("SELECT r FROM Review r LEFT JOIN FETCH r.user LEFT JOIN FETCH r.order WHERE r.product.id = :productId AND r.status = :status ORDER BY r.createdAt DESC")
    List<Review> findByProductIdAndStatusOrderByCreatedAtDesc(Long productId, Review.ReviewStatus status);

    // Lấy tất cả review của một user
    @Query("SELECT r FROM Review r LEFT JOIN FETCH r.product LEFT JOIN FETCH r.order WHERE r.user.id = :userId ORDER BY r.createdAt DESC")
    List<Review> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Lấy tất cả review (với fetch user và product)
    @Query("SELECT r FROM Review r LEFT JOIN FETCH r.user LEFT JOIN FETCH r.product LEFT JOIN FETCH r.order ORDER BY r.createdAt DESC")
    List<Review> findAllByOrderByCreatedAtDesc();

    // Đếm số review chờ duyệt
    long countByStatus(Review.ReviewStatus status);

    // Tính rating trung bình của sản phẩm
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.product.id = :productId AND r.status = 'APPROVED'")
    Double getAverageRatingByProductId(Long productId);

    // Đếm số review của sản phẩm
    long countByProductIdAndStatus(Long productId, Review.ReviewStatus status);

    // Kiểm tra user đã review sản phẩm chưa
    boolean existsByUserIdAndProductId(Long userId, Long productId);
}
