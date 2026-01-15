package com.example.first_time_user.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequest {

    private String orderId;
    private String userId;
    private List<OrderItem> items;
    private int orderAmount;   // total amount before discount

    // getters & setters
}

