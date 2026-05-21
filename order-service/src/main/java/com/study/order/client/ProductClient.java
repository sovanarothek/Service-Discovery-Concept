package com.study.order.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductClient {

    private final RestTemplate restTemplate;

    // Uses service name "product-service" instead of localhost:8081
    private static final String PRODUCT_URL = "http://product-service/api/products";

    public Object getAllProducts() {
        log.info("Calling product-service via Eureka...");
        return restTemplate.getForObject(PRODUCT_URL, Object.class);
    }

    public Object getProduct(Long id) {
        return restTemplate.getForObject(PRODUCT_URL + "/" + id, Object.class);
    }
}
