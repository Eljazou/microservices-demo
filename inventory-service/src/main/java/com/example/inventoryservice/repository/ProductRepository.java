package com.example.inventoryservice.repository;

import com.example.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

// Fournit gratuitement findAll, findById, save, deleteById...
public interface ProductRepository extends JpaRepository<Product, Long> {
}
