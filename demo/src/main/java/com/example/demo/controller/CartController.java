package com.example.demo.controller;

import com.example.demo.entity.*;
import com.example.demo.model.CartItem;
import com.example.demo.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class CartController {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    OrderDetailRepository orderDetailRepository;

    @GetMapping("/add-to-cart/{id}")
    public String add(@PathVariable Long id, HttpSession session) {

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null) cart = new ArrayList<>();

        Product product = productRepository.findById(id).get();

        boolean found = false;

        for (CartItem item : cart) {
            if (item.getProduct().getId().equals(id)) {
                item.setQuantity(item.getQuantity() + 1);
                found = true;
            }
        }

        if (!found) {
            CartItem item = new CartItem();
            item.setProduct(product);
            item.setQuantity(1);
            cart.add(item);
        }

        session.setAttribute("cart", cart);

        return "redirect:/products";
    }

    @GetMapping("/cart")
    public String cart(HttpSession session, Model model) {

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        double total = 0;

        if (cart != null) {
            for (CartItem item : cart) {
                total += item.getProduct().getPrice() * item.getQuantity();
            }
        }

        model.addAttribute("cart", cart);
        model.addAttribute("total", total);

        return "cart";
    }

    @GetMapping("/checkout")
    public String checkout(HttpSession session) {

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        Order order = new Order();
        double total = 0;

        orderRepository.save(order);

        for (CartItem item : cart) {
            OrderDetail d = new OrderDetail();

            d.setOrder(order);
            d.setProduct(item.getProduct());
            d.setQuantity(item.getQuantity());

            total += item.getProduct().getPrice() * item.getQuantity();

            orderDetailRepository.save(d);
        }

        order.setTotal(total);
        orderRepository.save(order);

        session.removeAttribute("cart");

        return "redirect:/products";
    }
}