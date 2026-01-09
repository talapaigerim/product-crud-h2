package com.example.demo.product;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Product create(ProductRequest request) {
        Product product = new Product(
                request.name(),
                request.price()
        );
        return repository.save(product);
    }

    // READ ALL
    public List<Product> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // UPDATE
    public Product update(Long id, ProductRequest request) {
        Product product = getById(id);
        product.setName(request.name());
        product.setPrice(request.price());
        return repository.save(product);
    }

    // DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
