package com.example.demo;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner init(ProductRepository productRepo, CategoryRepository cateRepo) {
        return args -> {

            // tránh bị insert trùng
            if (productRepo.count() > 0) return;

            // CATEGORY
            Category ao = new Category();
            ao.setName("Áo");
            cateRepo.save(ao);

            Category quan = new Category();
            quan.setName("Quần");
            cateRepo.save(quan);

            // ===== 10 PRODUCTS =====

            productRepo.save(create("Áo thun basic", 150000,
                    "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab", ao));

            productRepo.save(create("Áo sơ mi trắng", 250000,
                    "https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf", ao));

            productRepo.save(create("Áo hoodie", 400000,
                    "https://images.unsplash.com/photo-1556821840-3a63f95609a7", ao));

            productRepo.save(create("Áo khoác jean", 500000,
                    "https://images.unsplash.com/photo-1544022613-e87ca75a784a", ao));

            productRepo.save(create("Áo polo", 220000,
                    "https://images.unsplash.com/photo-1586363104862-3a5e2ab60d99", ao));

            productRepo.save(create("Quần jean xanh", 300000,
                    "https://images.unsplash.com/photo-1542272604-787c3835535d", quan));

            productRepo.save(create("Quần short", 200000,
                    "https://images.unsplash.com/photo-1593032465171-8f8f0d3a0c4f", quan));

            productRepo.save(create("Quần kaki", 280000,
                    "https://images.unsplash.com/photo-1584865288642-42078afe6942", quan));

            productRepo.save(create("Quần jogger", 260000,
                    "https://images.unsplash.com/photo-1552902865-b72c031ac5ea", quan));

            productRepo.save(create("Quần thể thao", 180000,
                    "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a", quan));
        };
    }

    // hàm tạo nhanh product
    private Product create(String name, double price, String img, Category c) {
        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        p.setImage(img);
        p.setCategory(c);
        return p;
    }
}