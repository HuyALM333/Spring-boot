package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.CartItem;
import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.model.Variant;
import com.example.My_projectDEMO.repository.ProductRepository;
import com.example.My_projectDEMO.repository.VariantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StockValidationService {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private VariantRepository variantRepository;

    /**
     * Validate stock cho từng cart item
     */
    public String validateCartItem(CartItem item) {
        Product product = productRepository.findById(item.getProduct().getId())
                .orElse(null);
        
        if (product == null) {
            return "Sản phẩm '" + item.getProduct().getName() + "' không tồn tại";
        }

        // Nếu có variantId, tìm theo ID (chính xác nhất)
        if (item.getVariantId() != null) {
            Optional<Variant> variantOpt = variantRepository.findById(item.getVariantId());
            
            if (variantOpt.isEmpty()) {
                // Variant không tồn tại, nhưng cho phép tiếp tục (sẽ check product stock)
                if (product.getQuantity() < item.getQuantity()) {
                    return String.format("Sản phẩm '%s' không đủ tồn kho. Hiện có: %d, yêu cầu: %d",
                            product.getName(),
                            product.getQuantity(),
                            item.getQuantity());
                }
                return null; // Allow checkout
            }

            Variant variant = variantOpt.get();
            if (!variant.hasEnoughStock(item.getQuantity())) {
                return String.format("Sản phẩm '%s' variant '%s' không đủ tồn kho. Hiện có: %d, yêu cầu: %d",
                        product.getName(),
                        variant.getVariantName(),
                        variant.getStock(),
                        item.getQuantity());
            }
        } 
        // Nếu có variant info (color/size) nhưng không có variantId, tìm theo pattern
        else if (item.getVariantColor() != null || item.getVariantSize() != null) {
            Optional<Variant> variantOpt = variantRepository.findByProductAndColorAndSize(
                    product.getId(),
                    item.getVariantColor(),
                    item.getVariantSize());

            if (variantOpt.isEmpty()) {
                // Không tìm thấy variant theo pattern, fallback sang product stock
                if (product.getQuantity() < item.getQuantity()) {
                    return String.format("Sản phẩm '%s' không đủ tồn kho. Hiện có: %d, yêu cầu: %d",
                            product.getName(),
                            product.getQuantity(),
                            item.getQuantity());
                }
                return null; // Allow checkout
            }

            Variant variant = variantOpt.get();
            if (!variant.hasEnoughStock(item.getQuantity())) {
                return String.format("Sản phẩm '%s' variant '%s' không đủ tồn kho. Hiện có: %d, yêu cầu: %d",
                        product.getName(),
                        variant.getVariantName(),
                        variant.getStock(),
                        item.getQuantity());
            }
        } 
        // Không có variant, check stock của product
        else {
            if (product.getQuantity() < item.getQuantity()) {
                return String.format("Sản phẩm '%s' không đủ tồn kho. Hiện có: %d, yêu cầu: %d",
                        product.getName(),
                        product.getQuantity(),
                        item.getQuantity());
            }
        }

        return null; // No error
    }

    /**
     * Validate stock cho danh sách cart items
     */
    public List<String> validateCartItems(List<CartItem> items) {
        List<String> errors = new ArrayList<>();
        
        for (CartItem item : items) {
            String error = validateCartItem(item);
            if (error != null) {
                errors.add(error);
            }
        }
        
        return errors;
    }
}
