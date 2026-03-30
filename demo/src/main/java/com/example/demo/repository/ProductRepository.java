package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findByNameContaining(String keyword, Pageable pageable);

    Page<Product> findByCategory_Id(Long categoryId, Pageable pageable);
}