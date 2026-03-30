package com.example.demo.model;

import com.example.demo.entity.Product;
import lombok.Data;

@Data
public class CartItem {
    private Product product;
    private int quantity;
}