//ProductServiceImpl.java
package com.eighti.training.backend.service;

import com.eighti.training.backend.dto.ProductCreateRequest;
import com.eighti.training.backend.dto.ProductResponse;
import com.eighti.training.backend.model.Category;
import com.eighti.training.backend.model.Product;
import com.eighti.training.backend.repository.CategoryRepository;
import com.eighti.training.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository repository,
                              CategoryRepository categoryRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductResponse create(ProductCreateRequest request) {

        validate(request);

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice().doubleValue());
        product.setStock(request.getStock());
        product.setCategory(category);

        return toResponse(repository.save(product));
    }

    @Override
    public ProductResponse update(Long id, ProductCreateRequest request) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        validate(request);

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        product.setName(request.getName());
        product.setPrice(request.getPrice().doubleValue());
        product.setStock(request.getStock());
        product.setCategory(category);

        return toResponse(repository.save(product));
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        return toResponse(product);
    }

    @Override
    public List<ProductResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void validate(ProductCreateRequest request) {
        if (request.getPrice() < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (request.getStock() < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        if (request.getCategoryId() == null) {
            throw new IllegalArgumentException("Category is required");
        }
    }

    private ProductResponse toResponse(Product product) {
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
}
