package com.example.billingservice.feign;

import com.example.billingservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Client REST déclaratif vers inventory-service (nom enregistré dans Eureka)
@FeignClient(name = "INVENTORY-SERVICE")
public interface InventoryRestClient {

    // Appelle GET http://INVENTORY-SERVICE/products/{id}
    @GetMapping("/products/{id}")
    Product findProductById(@PathVariable("id") Long id);
}
