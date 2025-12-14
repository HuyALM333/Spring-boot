package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ColorRepository extends JpaRepository<Color, String> {
    List<Color> findByColorNameContainingIgnoreCase(String colorName);
}