package com.cg.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entity.CartItem;
import com.cg.entity.Customer;
import com.cg.entity.Order;
import com.cg.entity.OrderItem;
import com.cg.entity.Product;
import com.cg.repo.CartItemRepository;
import com.cg.repo.CustomerRepository;
import com.cg.repo.OrderItemRepository;
import com.cg.repo.OrderRepository;
import com.cg.repo.ProductRepository;

@Service
public class EcommerceServiceImpl implements EcommerceService {

    @Autowired
    private CartItemRepository cartRepo;

    @Autowired
    private CustomerRepository customerRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private OrderItemRepository orderItemRepo;

    @Override
    public CartItem addToCart(Long customerId, Long productId, int qty) {

        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = new CartItem();
        item.setCustomer(customer);
        item.setProduct(product);
        item.setQuantity(qty);

        return cartRepo.save(item);
    }

	@Override
	public void removeFromCart(Long cartItemId) {
		cartRepo.deleteById(cartItemId);
		
	}

	@Override
	public List<CartItem> viewCart(Long customerId) {
		return cartRepo.findByCustomerCustomerId(customerId);
	}

	@Override
	public Order createOrder(Long customerId) {

	    Customer customer = customerRepo.findById(customerId)
	            .orElseThrow(() -> new RuntimeException("Customer not found"));

	    List<CartItem> cartItems = cartRepo.findByCustomerCustomerId(customerId);

	    Order order = new Order();
	    order.setCustomer(customer);
	    order.setStatus("CREATED");

	    Order savedOrder = orderRepo.save(order);

	    for (CartItem cart : cartItems) {
	        OrderItem oi = new OrderItem();
	        oi.setOrder(savedOrder);
	        oi.setProduct(cart.getProduct());
	        oi.setQuantity(cart.getQuantity());

	        orderItemRepo.save(oi);
	    }

	    cartRepo.deleteAll(cartItems);

	    return savedOrder;
	}

	@Override
	public void cancelOrder(Long orderId) {
	    Order order = orderRepo.findById(orderId)
	            .orElseThrow(() -> new RuntimeException("Order not found"));

	    order.setStatus("CANCELLED");
	    orderRepo.save(order);
	}

	@Override
	public List<Order> viewOrders(Long customerId) {
	    return orderRepo.findByCustomerCustomerId(customerId);
	}

	@Override
	public List<OrderItem> viewOrderItems(Long orderId) {
	    return orderItemRepo.findByOrderOrderId(orderId);
	}

}
