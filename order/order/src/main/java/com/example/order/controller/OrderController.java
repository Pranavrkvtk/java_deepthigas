package com.example.order.controller;

import com.example.order.entity.Order;
import com.example.order.security.JwtUtil;
import com.example.order.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;
    private final JwtUtil jwtUtil;

    public OrderController(OrderService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    // 🔥 CREATE ORDER
    @PostMapping
    public Order createOrder(@RequestHeader("Authorization") String authHeader,
                             @RequestParam Long productId,
                             @RequestParam Integer quantity) {

        String token = authHeader.replace("Bearer ", "");

        String username = jwtUtil.extractUsername(token);
        String role = jwtUtil.extractRole(token);

        if (!role.equals("CUSTOMER")) {
            throw new RuntimeException("Only customers can place orders");
        }

        return service.placeOrder(productId, quantity, username);
    }

    // 🔥 USER ORDERS (NO CONFLICT)
    @GetMapping("/my")
    public List<Order> myOrders(@RequestHeader("Authorization") String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing token");
        }

        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);

        return service.getOrdersByUsername(username);
    }

    // 🔥 GET BY ID (SAFE)
    @GetMapping("/id/{id}")
    public Order getOrder(@PathVariable Long id) {
        return service.getOrderById(id);
    }
}