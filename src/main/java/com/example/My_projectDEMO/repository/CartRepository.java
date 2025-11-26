package com.example.My_projectDEMO.repository;

import org.springframework.stereotype.Repository;
import com.example.My_projectDEMO.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

}
