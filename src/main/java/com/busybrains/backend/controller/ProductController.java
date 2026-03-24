package com.busybrains.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.busybrains.backend.entity.Product;
import com.busybrains.backend.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // Add new product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return repo.save(product);
    }

    // Update product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct) {
        return repo.findById(id)
                .map(product -> {
                    product.setName(updatedProduct.getName());
                    product.setPrice(updatedProduct.getPrice());
                    return repo.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        repo.deleteById(id);
        return "Product deleted successfully";
    }

    // Admin-only endpoint (matches your security config)
    @GetMapping("/admin/all")
    public List<Product> getAllForAdmin() {
        return repo.findAll();
    }
}