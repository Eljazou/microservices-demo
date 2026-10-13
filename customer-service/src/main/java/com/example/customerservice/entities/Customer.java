package com.example.customerservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Cette classe correspond à une table en base de données
@Data // Lombok : génère getters, setters, toString...
@NoArgsConstructor // Constructeur sans paramètre (obligatoire pour JPA)
@AllArgsConstructor // Constructeur avec tous les paramètres
@Builder // Permet de créer un objet avec Customer.builder()...build()
public class Customer {

    @Id // Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incrémentée par la base
    private Long id;
    private String name;
    private String email;
}
