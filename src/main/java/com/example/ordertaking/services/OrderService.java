package com.example.ordertaking.services;

import com.example.ordertaking.dto.OrderItemRequest;
import com.example.ordertaking.dto.OrderRequest;
import com.example.ordertaking.dto.OrderResponse;
import com.example.ordertaking.entity.Order;
import com.example.ordertaking.entity.OrderItem;
import com.example.ordertaking.entity.Product;
import com.example.ordertaking.repositories.OrderRepository;
import com.example.ordertaking.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public OrderResponse placeOrder(OrderRequest request) {

        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0;

        for (OrderItemRequest itemReq : request.getItems()) {

            Product product = productRepository
                    .findById(itemReq.getProductId())
                    .orElseThrow(() ->
                            new RuntimeException("Product not found"));

            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setUom(product.getUom());
            item.setPrice(product.getPrice());
            item.setQuantity(itemReq.getQuantity());
            item.setOrder(order);

            totalAmount += product.getPrice() * itemReq.getQuantity();
            orderItems.add(item);
        }

        order.setTotalAmount(totalAmount);
        order.setItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        OrderResponse response = new OrderResponse();
        response.setOrderId(savedOrder.getId());
        response.setMessage("Order placed successfully");

        return response;
    }
}
