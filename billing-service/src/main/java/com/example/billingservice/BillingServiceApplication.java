package com.example.billingservice;

import com.example.billingservice.entities.Bill;
import com.example.billingservice.entities.ProductItem;
import com.example.billingservice.repository.BillRepository;
import com.example.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
@EnableFeignClients // Active la détection des interfaces annotées @FeignClient
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    // Exécuté au démarrage : crée une facture de test
    // (on utilise seulement des ids : customer 1, produits 1 et 2 existent déjà dans les autres services)
    @Bean
    CommandLineRunner start(BillRepository billRepository, ProductItemRepository productItemRepository) {
        return args -> {
            Bill bill = billRepository.save(
                    Bill.builder().billingDate(new Date()).customerId(1L).build());

            productItemRepository.save(
                    ProductItem.builder().bill(bill).productId(1L).quantity(2).price(8000).build());
            productItemRepository.save(
                    ProductItem.builder().bill(bill).productId(2L).quantity(1).price(1500).build());
        };
    }
}
