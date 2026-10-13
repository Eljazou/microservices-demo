package com.example.billingservice.web;

import com.example.billingservice.entities.Bill;
import com.example.billingservice.feign.CustomerRestClient;
import com.example.billingservice.feign.InventoryRestClient;
import com.example.billingservice.repository.BillRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bills")
public class BillController {

    private final BillRepository billRepository;
    private final CustomerRestClient customerRestClient;
    private final InventoryRestClient inventoryRestClient;

    // Valeur lue depuis le Config Service
    @Value("${billing.welcome-message:non défini}")
    private String welcomeMessage;

    public BillController(BillRepository billRepository,
                          CustomerRestClient customerRestClient,
                          InventoryRestClient inventoryRestClient) {
        this.billRepository = billRepository;
        this.customerRestClient = customerRestClient;
        this.inventoryRestClient = inventoryRestClient;
    }

    // GET /bills : liste des factures (sans les détails client / produit)
    @GetMapping
    public List<Bill> findAll() {
        return billRepository.findAll();
    }

    // GET /bills/1 : facture complète
    @GetMapping("/{id}")
    public Bill getBill(@PathVariable Long id) {
        // 1. Récupère la facture en base
        Bill bill = billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture introuvable : " + id));

        // 2. Appelle customer-service (via Feign) pour obtenir le client
        bill.setCustomer(customerRestClient.findCustomerById(bill.getCustomerId()));

        // 3. Pour chaque ligne, appelle inventory-service (via Feign) pour obtenir le produit
        bill.getProductItems().forEach(item ->
                item.setProduct(inventoryRestClient.findProductById(item.getProductId())));

        return bill;
    }

    // GET /bills/config : montre la valeur reçue du Config Service
    @GetMapping("/config")
    public String config() {
        return welcomeMessage;
    }
}
