package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.Variant;
import com.example.My_projectDEMO.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VariantRepository extends JpaRepository<Variant, Long> {

    /**
     * Tìm tất cả variants của một product
     */
    List<Variant> findByProduct(Product product);

    /**
     * Tìm tất cả variants của một product theo product ID
     */
    List<Variant> findByProductId(int productId);

    /**
     * Tìm variant theo product và variant name
     * (variant name có thể là "Đỏ-M", "Xanh-L", etc.)
     */
    Optional<Variant> findByProductIdAndVariantName(int productId, String variantName);

    /**
     * Tìm variant theo product ID và thông tin color/size
     * Giả sử variantName format: "{color}-{size}" hoặc chỉ "{color}" hoặc chỉ
     * "{size}"
     */
    @Query("SELECT v FROM Variant v WHERE v.product.id = :productId " +
            "AND (:color IS NULL OR v.variantName LIKE CONCAT('%', :color, '%')) " +
            "AND (:size IS NULL OR v.variantName LIKE CONCAT('%', :size, '%'))")
    Optional<Variant> findByProductAndColorAndSize(@Param("productId") int productId,
            @Param("color") String color,
            @Param("size") String size);
}
