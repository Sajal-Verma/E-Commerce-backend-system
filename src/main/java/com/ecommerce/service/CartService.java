package com.ecommerce.service;

import com.ecommerce.entity.Cart;

public interface CartService {

    Cart getCartForUser(Long userId);

    Cart addProductToCart(Long userId, Long productId, int quantity);

    Cart removeProductFromCart(Long userId, Long productId);
}
