package com.eighti.training.backend.dto;

public class CartItemResponse {

    private Long id;
    private String productName;
    private Double price;
    private Integer quantity;
    private Double subtotal;

    public CartItemResponse(Long id,
                            String productName,
                            Double price,
                            Integer quantity,
                            Double subtotal) {
        this.id = id;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    public Long getId() { return id; }
    public String getProductName() { return productName; }
    public Double getPrice() { return price; }
    public Integer getQuantity() { return quantity; }
    public Double getSubtotal() { return subtotal; }
}
