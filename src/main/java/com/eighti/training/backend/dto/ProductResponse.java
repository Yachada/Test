package com.eighti.training.backend.dto;

import com.eighti.training.backend.model.Product;

public class ProductResponse {

    private Long id;
    private String name;
    private Double price;
    private Integer stock;
    private String categoryName;

    public ProductResponse(Long id,
                           String name,
                           Double price,
                           Integer stock,
                           String categoryName) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.categoryName = categoryName;
    }

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                product.getCategory() != null
                        ? product.getCategory().getName()
                        : null
        );
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Double getPrice() { return price; }
    public Integer getStock() { return stock; }
    public String getCategoryName() { return categoryName; }
}
