package com.example.customerservice.repository;

import com.example.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository fournit déjà : findAll, findById, save, deleteById...
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
