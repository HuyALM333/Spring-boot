package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.ProductDetail;
import com.example.My_projectDEMO.model.ProductDetailID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductDetailRepository extends JpaRepository<ProductDetail, ProductDetailID> {
    List<ProductDetail> findByProductId(int productId);
    
}