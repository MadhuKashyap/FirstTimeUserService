package com.example.first_time_user.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PromotionRequest {

    private String requestId;   // idempotency key (usually orderId)
    private String orderId;
    private String userId;
    private int orderAmount;
    private List<OrderItem> items;

    // getters & setters
}

