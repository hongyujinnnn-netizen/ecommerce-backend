package com.backend.ecommerce.service;

import com.backend.ecommerce.entity.Product;
import com.backend.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private org.springframework.jdbc.core.JdbcTemplate jdbcTemplate;

    @jakarta.annotation.PostConstruct
    public void init() {
        try {
            // Force the image column to TEXT to support Base64 uploads, as Hibernate update won't change existing column types
            jdbcTemplate.execute("ALTER TABLE products ALTER COLUMN image TYPE TEXT;");
        } catch (Exception e) {
            System.out.println("Could not alter table (might already be TEXT or table missing): " + e.getMessage());
        }
    }

    public org.springframework.data.domain.Page<Product> getProducts(org.springframework.data.domain.Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
