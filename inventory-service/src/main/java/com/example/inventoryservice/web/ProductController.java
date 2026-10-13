package com.example.inventoryservice.web;

import com.example.inventoryservice.entities.Product;
import com.example.inventoryservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products") // Toutes les URLs commencent par /products
public class ProductController {

    private final ProductRepository productRepository;

    // Valeurs lues depuis le Config Service
    @Value("${global.message:non défini}")
    private String globalMessage;
    @Value("${inventory.welcome-message:non défini}")
    private String welcomeMessage;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET /products : liste des produits
    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // GET /products/1 : un produit par son id
    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable : " + id));
    }

    // POST /products : ajoute un produit
    @PostMapping
    public Product save(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // GET /products/config : montre les valeurs reçues du Config Service
    @GetMapping("/config")
    public String config() {
        return globalMessage + " | " + welcomeMessage;
    }
}
