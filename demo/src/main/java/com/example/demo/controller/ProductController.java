package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/products")
    public String list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String sort,
            Model model) {

        // SORT
        Sort sorting = Sort.unsorted();
        if ("asc".equals(sort)) {
            sorting = Sort.by("price").ascending();
        } else if ("desc".equals(sort)) {
            sorting = Sort.by("price").descending();
        }

        Pageable pageable = PageRequest.of(page, 5, sorting);
        Page<Product> pageData;

        // SEARCH + FILTER
        if (keyword != null && !keyword.isEmpty()) {
            pageData = productRepository.findByNameContaining(keyword, pageable);
        } else if (categoryId != null) {
            pageData = productRepository.findByCategory_Id(categoryId, pageable);
        } else {
            pageData = productRepository.findAll(pageable);
        }

        model.addAttribute("products", pageData.getContent());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());

        return "product-list";
    }
}