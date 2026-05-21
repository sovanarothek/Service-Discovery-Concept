package com.study.product.controller;

import com.study.product.model.Product;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    public List<Product> getAllProducts() {
        return List.of(
            new Product(1L, "Laptop", 999.99),
            new Product(2L, "Phone", 499.99),
            new Product(3L, "Tablet", 299.99)
        );
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return new Product(id, "Product-" + id, 100.0 * id);
    }
}
