// CheckoutService.java
package com.eighti.training.backend.service;

import com.eighti.training.backend.model.*;
import com.eighti.training.backend.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CheckoutService {

    private final CartRepository cartRepo;
    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;
    private final ProductRepository productRepo;
    private final PaymentRepository paymentRepo;
    private final DiningTableRepository tableRepo;

    public Order checkout(Long tableId) {

        DiningTable table = tableRepo.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        Cart cart = cartRepo
                .findByDiningTableAndCheckedOutFalse(table)
                .orElseThrow(() -> new RuntimeException("Cart is empty"));

        List<CartItem> cartItems = cart.getItems();

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setDiningTable(table);
        order.setStatus("CREATED");
        order = orderRepo.save(order);

        double total = 0;

        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();

            if (product.getStock() < cartItem.getQuantity()) {
                throw new RuntimeException("Not enough stock for " + product.getName());
            }

            product.setStock(product.getStock() - cartItem.getQuantity());
            productRepo.save(product);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setPrice(product.getPrice().doubleValue());
            item.setQuantity(cartItem.getQuantity());

            orderItemRepo.save(item);

            total += product.getPrice() * cartItem.getQuantity();
        }

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(total);
        payment.setStatus("PAID");
        payment.setPaidAt(LocalDateTime.now());
        paymentRepo.save(payment);

        // mark cart closed
        cart.setCheckedOut(true);

        order.setTotalPrice(total);
        return orderRepo.save(order);
    }
}


