//CartController.java
package com.eighti.training.backend.controller;

import com.eighti.training.backend.dto.CartItemResponse;
import com.eighti.training.backend.model.CartItem;
import com.eighti.training.backend.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add to cart
    @PostMapping("/add")
    public String addToCart(@RequestParam Long tableId,
                            @RequestParam Long productId,
                            @RequestParam int qty) {
        cartService.addToCart(tableId, productId, qty);
        return "Added to cart";
    }

    // View cart
    @GetMapping("/{tableId}")
    public List<CartItemResponse> viewCart(@PathVariable Long tableId) {
        return cartService.viewCart(tableId);
    }

    // Update quantity
    @PutMapping("/update")
    public String updateQty(@RequestParam Long cartItemId,
                            @RequestParam int qty) {
        cartService.updateQuantity(cartItemId, qty);
        return "Updated";
    }

    // Remove item
    @DeleteMapping("/remove/{cartItemId}")
    public String remove(@PathVariable Long cartItemId) {
        cartService.removeItem(cartItemId);
        return "Removed";
    }


    // Total
    @GetMapping("/total/{tableId}")
    public double total(@PathVariable Long tableId) {
        return cartService.calculateTotal(tableId);
    }

    // Clear cart
    @DeleteMapping("/clear/{tableId}")
    public String clear(@PathVariable Long tableId) {
        cartService.clearCart(tableId);
        return "Cleared";
    }
}
