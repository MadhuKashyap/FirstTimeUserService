package com.example.first_time_user.pojo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "promotion")
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "promo_id", nullable = false, unique = true)
    private String promoId;

    @Column(name = "promo_type", nullable = false)
    private String promoType; // FIRST_TIME

    @Column(name = "discount_amount", nullable = false)
    private int discountAmount;

    @Column(nullable = false)
    private String status; // ACTIVE / INACTIVE

    private Instant startTime;
    private Instant endTime;

    // getters & setters
}