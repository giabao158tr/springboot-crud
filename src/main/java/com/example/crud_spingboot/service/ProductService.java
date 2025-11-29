package com.example.crud_spingboot.service;

import org.springframework.stereotype.Service;

import com.example.crud_spingboot.entity.Product;
import com.example.crud_spingboot.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public void save(Product p) {
        repo.save(p);
    }

    public Product getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
