package com.eighti.training.backend.controller;

import com.eighti.training.backend.model.Order;
import com.eighti.training.backend.service.CheckoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final CheckoutService checkoutService;

    @PostMapping("/{diningTableId}")
    public Order checkout(@PathVariable Long diningTableId) {
        return checkoutService.checkout(diningTableId);
    }
}

