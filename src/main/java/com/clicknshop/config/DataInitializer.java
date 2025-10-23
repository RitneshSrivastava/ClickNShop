package com.clicknshop.config;

import com.clicknshop.model.Product;
import com.clicknshop.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(ProductRepository productRepository) {
        return args -> {
            // Product 1
            Product laptop = new Product();
            laptop.setName("Gaming Laptop");
            laptop.setPrice(120000.00);
            laptop.setImageUrl("https://m.media-amazon.com/images/I/71K2g5r7l6L._SL1500_.jpg");
            productRepository.save(laptop);

            // Product 2
            Product headphones = new Product();
            headphones.setName("Wireless Headphones");
            headphones.setPrice(8500.00);
            headphones.setImageUrl("https://m.media-amazon.com/images/I/61yE2+g9LzL._SL1500_.jpg");
            productRepository.save(headphones);

            // Product 3
            Product keyboard = new Product();
            keyboard.setName("Mechanical Keyboard");
            keyboard.setPrice(12000.00);
            keyboard.setImageUrl("https://m.media-amazon.com/images/I/71xB6i24r2L._SL1500_.jpg");
            productRepository.save(keyboard);

            // Product 4
            Product mouse = new Product();
            mouse.setName("Gaming Mouse");
            mouse.setPrice(4500.00);
            mouse.setImageUrl("https://m.media-amazon.com/images/I/61-h1Z-k-FL._SL1500_.jpg");
            productRepository.save(mouse);
        };
    }
}