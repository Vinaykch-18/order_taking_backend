package com.example.ordertaking.controllers;

import com.example.ordertaking.dto.*;
import com.example.ordertaking.entity.Order;
import com.example.ordertaking.entity.OrderItem;
import com.example.ordertaking.repositories.OrderRepository;
import com.example.ordertaking.services.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;

    public OrderController(OrderService orderService,
                           OrderRepository orderRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    // PLACE ORDER
    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> placeOrder(
            @RequestBody OrderRequest request) {

        OrderResponse response = orderService.placeOrder(request);

        return ResponseEntity.status(201).body(
                new ApiResponse<>(201, "Order placed successfully", response)
        );
    }

    // ORDER HISTORY
    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderHistoryResponse>>> getOrders(
            @RequestParam Long userId) {

        List<OrderHistoryResponse> orders = orderRepository
                .findByUserId(userId)
                .stream()
                .map(order -> {

                    OrderHistoryResponse res = new OrderHistoryResponse();
                    res.setOrderId(order.getId());
                    res.setOrderDate(order.getOrderDate());
                    res.setTotalAmount(order.getTotalAmount());

                    // ✅ JOIN PRODUCT NAMES
                    String productNames = order.getItems()
                            .stream()
                            .map(OrderItem::getProductName)
                            .distinct()
                            .collect(Collectors.joining(", "));

                    res.setProductNames(productNames);

                    return res;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Order history fetched", orders)
        );
    }
    // ORDER DETAILS (CORRECT)
    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<OrderDetailResponse>> getOrderDetails(
            @PathVariable Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        OrderDetailResponse response = new OrderDetailResponse();
        response.setOrderId(order.getId());
        response.setTotalAmount(order.getTotalAmount());

        List<OrderItemDetailResponse> items =
                order.getItems().stream().map(item -> {
                    OrderItemDetailResponse dto = new OrderItemDetailResponse();
                    dto.setProductId(item.getProductId());
                    dto.setProductName(item.getProductName());
                    dto.setUom(item.getUom());
                    dto.setQuantity(item.getQuantity());
                    dto.setPrice(item.getPrice());
                    return dto;
                }).collect(Collectors.toList());

        response.setItems(items);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Order details fetched", response)
        );
    }
}
