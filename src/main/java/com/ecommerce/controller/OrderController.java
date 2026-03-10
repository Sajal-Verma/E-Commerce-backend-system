package com.ecommerce.controller;

import com.ecommerce.entity.Order;
import com.ecommerce.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // 🔒 Place order
    @PostMapping("/place")
    public Order placeOrder(Authentication authentication) {
        Long userId = Long.parseLong(authentication.getName());
        return orderService.placeOrder(userId);
    }

    // 🔒 View user orders
    @GetMapping
    public List<Order> getMyOrders(Authentication authentication) {
        Long userId = Long.parseLong(authentication.getName());
        return orderService.getOrdersForUser(userId);
    }
}
