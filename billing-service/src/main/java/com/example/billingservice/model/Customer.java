package com.example.billingservice.model;

import lombok.Data;

// Simple objet (pas une entité JPA) : reçoit les données JSON renvoyées par customer-service
@Data
public class Customer {
    private Long id;
    private String name;
    private String email;
}
