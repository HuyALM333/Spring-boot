package com.example.My_projectDEMO.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.My_projectDEMO.model.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Integer> {
    // Custom query methods (if needed) can be defined here
} 