package com.ecommerce.service;

import com.ecommerce.entity.Order;

import java.util.List;

public interface OrderService {

    Order placeOrder(Long userId);

    List<Order> getOrdersForUser(Long userId);
}
