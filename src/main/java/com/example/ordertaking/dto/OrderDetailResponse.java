package com.example.ordertaking.dto;

import java.util.List;

public class OrderDetailResponse {

    private Long orderId;
    private Double totalAmount;
    private List<OrderItemDetailResponse> items;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<OrderItemDetailResponse> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDetailResponse> items) {
        this.items = items;
    }
}
