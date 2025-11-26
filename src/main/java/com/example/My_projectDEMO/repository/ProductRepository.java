package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

        /**
         * Tìm sản phẩm theo category
         */
        List<Product> findByCategoryId(int categoryId);

        /**
         * Tìm sản phẩm nổi bật (featured = true)
         */
        List<Product> findByFeaturedTrue();

        /**
         * Tìm sản phẩm theo brand
         */
        List<Product> findByBrandId(int brandId);

        /**
         * Tìm sản phẩm theo slug (để SEO)
         */
        Optional<Product> findBySlug(String slug);

        /**
         * Tìm sản phẩm có giảm giá
         */
        @Query("SELECT p FROM Product p WHERE p.discount > 0 AND p.status = true ORDER BY p.discount DESC")
        List<Product> findProductsWithDiscount();

        /**
         * Tìm sản phẩm có sẵn (quantity > 0 và status = true)
         */
        @Query("SELECT p FROM Product p WHERE p.quantity > 0 AND p.status = true ORDER BY p.createdAt DESC")
        List<Product> findAvailableProducts();

        /**
         * Tìm sản phẩm mới nhất
         */
        @Query("SELECT p FROM Product p WHERE p.status = true ORDER BY p.createdAt DESC")
        List<Product> findNewestProducts();

        /**
         * Tìm sản phẩm được xem nhiều nhất
         */
        @Query("SELECT p FROM Product p WHERE p.status = true ORDER BY p.viewCount DESC")
        List<Product> findMostViewedProducts();

        /**
         * Tìm kiếm sản phẩm theo từ khóa (tên hoặc mô tả)
         */
        @Query("SELECT p FROM Product p WHERE p.status = true AND " +
                        "(LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
                        "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
        List<Product> searchByKeyword(@Param("keyword") String keyword);

        /**
         * Tìm sản phẩm theo ID với productDetails, color và size (EAGER fetch)
         */
        @Query("SELECT DISTINCT p FROM Product p " +
                        "LEFT JOIN FETCH p.productDetails pd " +
                        "LEFT JOIN FETCH pd.color " +
                        "LEFT JOIN FETCH pd.size " +
                        "WHERE p.id = :id")
        Optional<Product> findByIdWithDetails(@Param("id") int id);
}