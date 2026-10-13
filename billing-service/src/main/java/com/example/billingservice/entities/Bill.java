package com.example.billingservice.entities;

import com.example.billingservice.model.Customer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter // @Getter/@Setter au lieu de @Data : évite les boucles infinies Bill <-> ProductItem
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date billingDate;

    // On ne stocke que l'id du client (il appartient à un autre micro-service)
    private Long customerId;

    // Une facture contient plusieurs lignes de produits
    @OneToMany(mappedBy = "bill", fetch = FetchType.EAGER)
    private List<ProductItem> productItems;

    // @Transient : non enregistré en base, rempli à la volée via Feign
    @Transient
    private Customer customer;
}
