package com.vignesh.jewel.service;

import com.vignesh.jewel.model.Product;
import com.vignesh.jewel.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product saveProduct(Product product) {
        return repository.save(product);
    }
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
    public Product getProductById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public List<Product> getProductsByCategory(String category) {
        return repository.findByCategory(category);
    }
    public List<Product> searchProducts(String keyword) {
        return repository.findByNameContainingIgnoreCase(keyword);
    }
    public List<Product> getLatestProducts() {
        return repository.findAllByOrderByIdDesc();
    }
}