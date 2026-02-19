package com.eighti.training.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCreateRequest {

    @NotNull
    private String name;

    @NotNull
    private Integer price;

    @NotNull
    private Integer stock;

    @NotNull
    private Long categoryId;
}
