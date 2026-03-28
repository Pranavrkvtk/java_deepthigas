package com.example.order.client;

import com.example.order.dto.Product; // ✅ IMPORTANT
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {

    @GetMapping("/api/v1/products/{id}")
    Product getProduct(@PathVariable Long id);
}