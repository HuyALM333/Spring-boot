package com.example.My_projectDEMO.repository;
import com.example.My_projectDEMO.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
