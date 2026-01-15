package com.example.first_time_user.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItem {

    private String productId;
    private int quantity;
    private int price; // per unit

    // getters & setters
}
