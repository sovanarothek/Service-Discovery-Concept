package com.study.order.controller;

import com.study.order.client.ProductClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final ProductClient productClient;

    @GetMapping("/products")
    public ResponseEntity<Object> getProducts() {
        // Fetches from product-service discovered via Eureka
        return ResponseEntity.ok(productClient.getAllProducts());
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Object> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productClient.getProduct(id));
    }
}
