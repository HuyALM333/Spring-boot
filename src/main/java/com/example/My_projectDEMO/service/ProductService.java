package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Lấy tất cả sản phẩm
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Lấy sản phẩm theo ID
     */
    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id);
    }

    /**
     * Lấy sản phẩm theo ID kèm productDetails (Color, Size)
     */
    public Optional<Product> getProductByIdWithDetails(int id) {
        return productRepository.findByIdWithDetails(id);
    }

    /**
     * Tìm kiếm sản phẩm theo keyword (tên hoặc mô tả)
     */
    public List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return productRepository.findAll();
        }
        return productRepository.searchByKeyword(keyword.trim());
    }

    /**
     * Lấy sản phẩm nổi bật với giới hạn số lượng
     */
    public List<Product> getFeaturedProducts(int limit) {
        return productRepository.findByFeaturedTrue()
                .stream()
                .limit(limit)
                .toList();
    }

    /**
     * Đếm tổng số sản phẩm
     */
    public long countProducts() {
        return productRepository.count();
    }

    /**
     * Lưu hoặc cập nhật sản phẩm
     */
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Xóa sản phẩm theo ID
     */
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    public Product getById(int id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        return optionalProduct.orElse(null);
    }

    /**
     * Lấy sản phẩm gợi ý dựa trên tên sản phẩm hiện tại
     * 
     * @param productName tên sản phẩm hiện tại
     * @param excludeId   ID sản phẩm hiện tại cần loại trừ
     * @return danh sách sản phẩm gợi ý (tối đa 8 sản phẩm)
     */
    public List<Product> findSimiProducts(String productName, int excludeId) {
        try {
            List<Product> allProducts = getAllProducts();

            if (allProducts == null || allProducts.isEmpty()) {
                return new ArrayList<>();
            }

            // Lấy sản phẩm khác (loại trừ sản phẩm hiện tại) và giới hạn 8 sản phẩm
            List<Product> suggestedProducts = allProducts.stream()
                    .filter(p -> p.getId() != excludeId) // Loại trừ sản phẩm hiện tại
                    .limit(8) // Giới hạn 8 sản phẩm
                    .collect(Collectors.toList());

            System.out
                    .println("Found " + suggestedProducts.size() + " suggested products for product ID: " + excludeId);
            return suggestedProducts;

        } catch (Exception e) {
            System.err.println("Error finding similar products: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

}