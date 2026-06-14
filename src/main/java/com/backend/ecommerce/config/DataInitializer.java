package com.backend.ecommerce.config;

import com.backend.ecommerce.entity.Product;
import com.backend.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

// @Component // Disabled so it doesn't auto-insert products on restart
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            System.out.println("Initializing database with mock products...");

            List<Product> products = Arrays.asList(
                    new Product("Product 1", 19.99, "/src/assets/Images/watch.jpg"),
                    new Product("Product 2", 29.99, "/src/assets/Images/robot.jpg"),
                    new Product("Product 3", 39.99, "/src/assets/Images/shirt.jpg"),
                    new Product("Product 4", 49.99, "/src/assets/Images/sandle.jpg"),
                    new Product("Product 5", 49.99, "/src/assets/Images/wwatch.jpg"),
                    new Product("Product 6", 49.99, "/src/assets/Images/dove.jpg"),
                    new Product("Product 7", 49.99, "/src/assets/Images/headphone.jpg"),
                    new Product("Product 8", 49.99, "/src/assets/Images/cap.jpg"),
                    new Product("Product 9", 49.99, "/src/assets/Images/boot1.jpg"),
                    new Product("Product 10", 49.99, "/src/assets/Images/bag.jpg")
            );

            productRepository.saveAll(products);
            System.out.println("Mock products successfully saved to the database!");
        } else {
            System.out.println("Database already contains products. Skipping initialization.");
        }
    }
}
