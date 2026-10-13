package com.example.billingservice.feign;

import com.example.billingservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Client REST déclaratif : Feign génère l'implémentation tout seul.
// name = nom du service tel qu'il apparaît dans Eureka (adresse résolue automatiquement)
@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerRestClient {

    // Appelle GET http://CUSTOMER-SERVICE/customers/{id}
    @GetMapping("/customers/{id}")
    Customer findCustomerById(@PathVariable("id") Long id);
}
