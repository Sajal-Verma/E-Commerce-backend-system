package com.ecommerce.controller;

import com.ecommerce.entity.Cart;
import com.ecommerce.service.CartService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // 🔒 View cart
    @GetMapping
    public Cart getCart(Authentication authentication) {
        Long userId = Long.parseLong(authentication.getName());
        return cartService.getCartForUser(userId);
    }

    // 🔒 Add product to cart
    @PostMapping("/add")
    public Cart addToCart(Authentication authentication,
                          @RequestParam Long productId,
                          @RequestParam int quantity) {

        Long userId = Long.parseLong(authentication.getName());
        return cartService.addProductToCart(userId, productId, quantity);
    }

    // 🔒 Remove product from cart
    @DeleteMapping("/remove")
    public Cart removeFromCart(Authentication authentication,
                               @RequestParam Long productId) {

        Long userId = Long.parseLong(authentication.getName());
        return cartService.removeProductFromCart(userId, productId);
    }
}
