package com.example.customerservice.web;

import com.example.customerservice.entities.Customer;
import com.example.customerservice.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Les méthodes retournent du JSON
@RequestMapping("/customers") // Toutes les URLs commencent par /customers
public class CustomerController {

    private final CustomerRepository customerRepository;

    // Valeurs lues depuis le Config Service (valeur par défaut après ":")
    @Value("${global.message:non défini}")
    private String globalMessage;
    @Value("${customer.welcome-message:non défini}")
    private String welcomeMessage;

    // Injection de dépendance par le constructeur
    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // GET /customers : liste de tous les clients
    @GetMapping
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    // GET /customers/1 : un client par son id
    @GetMapping("/{id}")
    public Customer findById(@PathVariable Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + id));
    }

    // POST /customers : ajoute un client (le JSON est dans le corps de la requête)
    @PostMapping
    public Customer save(@RequestBody Customer customer) {
        return customerRepository.save(customer);
    }

    // GET /customers/config : montre les valeurs reçues du Config Service
    @GetMapping("/config")
    public String config() {
        return globalMessage + " | " + welcomeMessage;
    }
}
