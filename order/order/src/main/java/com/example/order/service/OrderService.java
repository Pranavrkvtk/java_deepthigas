package com.example.order.service;

import com.example.order.client.ProductClient;
import com.example.order.dto.Product;
import com.example.order.entity.Order;
import com.example.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductClient productClient;

    public OrderService(OrderRepository repository, ProductClient productClient) {
        this.repository = repository;
        this.productClient = productClient;
    }

    // 🔥 CREATE ORDER (WITH USER)
    public Order placeOrder(Long productId, Integer quantity, String username) {

        Product product = productClient.getProduct(productId);

        double total = product.getPrice() * quantity;

        Order order = new Order();
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setTotalPrice(total);

        // ✅ VERY IMPORTANT
        order.setUsername(username);

        return repository.save(order);
    }

    // 🔥 GET ORDER BY ID
    public Order getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // 🔥 GET ORDERS FOR LOGGED-IN USER
    public List<Order> getOrdersByUsername(String username) {
        return repository.findByUsername(username);
    }
}