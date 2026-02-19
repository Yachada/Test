// CartService.java
package com.eighti.training.backend.service;

import com.eighti.training.backend.dto.CartItemResponse;
import com.eighti.training.backend.model.Cart;
import com.eighti.training.backend.model.CartItem;
import com.eighti.training.backend.model.DiningTable;
import com.eighti.training.backend.model.Product;
import com.eighti.training.backend.repository.CartRepository;
import com.eighti.training.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.eighti.training.backend.repository.CartItemRepository;
import com.eighti.training.backend.repository.DiningTableRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartService {

    private final CartRepository cartRepo;
    private final CartItemRepository cartItemRepo;
    private final ProductRepository productRepo;
    private final DiningTableRepository tableRepo;

    public CartService(CartRepository cartRepo,
                       CartItemRepository cartItemRepo,
                       ProductRepository productRepo,
                       DiningTableRepository tableRepo) {
        this.cartRepo = cartRepo;
        this.cartItemRepo = cartItemRepo;
        this.productRepo = productRepo;
        this.tableRepo = tableRepo;
    }

    // Add Product to Cart
    public void addToCart(Long tableId, Long productId, int qty) {

        DiningTable table = tableRepo.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        Cart cart = cartRepo
                .findByDiningTableAndCheckedOutFalse(table)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setDiningTable(table);
                    newCart.setCheckedOut(false);
                    return cartRepo.save(newCart);
                });

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = cartItemRepo
                .findByCartIdAndProductId(cart.getId(), productId)
                .orElse(null);

        int currentQty = item != null ? item.getQuantity() : 0;

        if (product.getStock() < currentQty + qty) {
            throw new RuntimeException("Not enough stock");
        }

        if (item != null) {
            item.setQuantity(currentQty + qty);
        } else {
            item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(qty);
        }

        cartItemRepo.save(item);
    }

    public List<CartItemResponse> viewCart(Long tableId) {

        DiningTable table = tableRepo.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        Optional<Cart> optionalCart =
                cartRepo.findByDiningTableAndCheckedOutFalse(table);

        if (optionalCart.isEmpty()) {
            return new ArrayList<>(); // return empty cart instead of crashing
        }

        Cart cart = optionalCart.get();

        return cartItemRepo.findByCartId(cart.getId())
                .stream()
                .map(item -> new CartItemResponse(
                        item.getId(),
                        item.getProduct().getName(),
                        item.getProduct().getPrice(),
                        item.getQuantity(),
                        item.getProduct().getPrice() * item.getQuantity()
                ))
                .toList();
    }


    public double calculateTotal(Long tableId) {

        DiningTable table = tableRepo.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        Optional<Cart> optionalCart =
                cartRepo.findByDiningTableAndCheckedOutFalse(table);

        if (optionalCart.isEmpty()) {
            return 0;
        }

        Cart cart = optionalCart.get();

        return cartItemRepo.findByCartId(cart.getId())
                .stream()
                .mapToDouble(item ->
                        item.getProduct().getPrice() * item.getQuantity()
                )
                .sum();
    }


    public void updateQuantity(Long cartItemId, int qty) {

        CartItem item = cartItemRepo.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (qty <= 0) {
            cartItemRepo.delete(item);
        } else {
            item.setQuantity(qty);
            cartItemRepo.save(item);
        }
    }

    public void removeItem(Long cartItemId) {

        if (!cartItemRepo.existsById(cartItemId)) {
            throw new RuntimeException("Cart item not found");
        }

        cartItemRepo.deleteById(cartItemId);
    }

    public void clearCart(Long tableId) {

        DiningTable table = tableRepo.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        Optional<Cart> optionalCart =
                cartRepo.findByDiningTableAndCheckedOutFalse(table);

        if (optionalCart.isEmpty()) {
            return; // nothing to clear
        }

        Cart cart = optionalCart.get();

        cartItemRepo.deleteAll(
                cartItemRepo.findByCartId(cart.getId())
        );
    }
}
