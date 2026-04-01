package com.cg.service;

import java.util.List;

import com.cg.entity.CartItem;
import com.cg.entity.Order;
import com.cg.entity.OrderItem;

public interface EcommerceService {

    CartItem addToCart(Long customerId, Long productId, int qty);

    void removeFromCart(Long cartItemId);

    List<CartItem> viewCart(Long customerId);

    Order createOrder(Long customerId);

    void cancelOrder(Long orderId);

    List<Order> viewOrders(Long customerId);

    List<OrderItem> viewOrderItems(Long orderId);
}
