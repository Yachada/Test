package com.eighti.training.backend.service;

import com.eighti.training.backend.dto.ProductCreateRequest;
import com.eighti.training.backend.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductCreateRequest request);
    ProductResponse getById(Long id);
    ProductResponse update(Long id, ProductCreateRequest request);
    List<ProductResponse> getAll();
    void delete(Long id);
}
