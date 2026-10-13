package com.example.billingservice.entities;

import com.example.billingservice.model.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // On ne stocke que l'id du produit (il appartient à inventory-service)
    private Long productId;
    private int quantity;
    private double price;

    // Plusieurs lignes appartiennent à une facture
    // @JsonIgnore : évite la boucle infinie Bill -> ProductItem -> Bill dans le JSON
    @ManyToOne
    @JsonIgnore
    private Bill bill;

    // Non enregistré en base : rempli à la volée via Feign
    @Transient
    private Product product;
}
