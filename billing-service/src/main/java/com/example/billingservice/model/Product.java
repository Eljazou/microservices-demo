package com.example.billingservice.model;

import lombok.Data;

// Simple objet (pas une entité JPA) : reçoit les données JSON renvoyées par inventory-service
@Data
public class Product {
    private Long id;
    private String name;
    private double price;
    private int quantity;
}
