package com.cg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cg.entity.CartItem;
import com.cg.entity.Order;
import com.cg.entity.OrderItem;
import com.cg.service.EcommerceService;

@RestController
@RequestMapping("/ecommerce")
public class EcommerceController {

    @Autowired
    private EcommerceService service;

    @PostMapping("/cart/add")
    public CartItem addToCart(@RequestParam Long customerId,
                              @RequestParam Long productId,
                              @RequestParam int qty) {
        return service.addToCart(customerId, productId, qty);
    }

    @DeleteMapping("/cart/remove/{id}")
    public void remove(@PathVariable Long id) {
        service.removeFromCart(id);
    }

    @GetMapping("/cart/{customerId}")
    public List<CartItem> viewCart(@PathVariable Long customerId) {
        return service.viewCart(customerId);
    }

    @PostMapping("/order/{customerId}")
    public Order createOrder(@PathVariable Long customerId) {
        return service.createOrder(customerId);
    }

    @PutMapping("/order/cancel/{orderId}")
    public void cancelOrder(@PathVariable Long orderId) {
        service.cancelOrder(orderId);
    }

    @GetMapping("/orders/{customerId}")
    public List<Order> viewOrders(@PathVariable Long customerId) {
        return service.viewOrders(customerId);
    }

    @GetMapping("/order/items/{orderId}")
    public List<OrderItem> viewItems(@PathVariable Long orderId) {
        return service.viewOrderItems(orderId);
    }
}
