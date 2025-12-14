package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SizeRepository extends JpaRepository<Size, String> {
    List<Size> findBySizeNameContainingIgnoreCase(String sizeName);
}