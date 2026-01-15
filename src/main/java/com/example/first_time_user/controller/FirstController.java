package com.example.first_time_user.controller;

import com.example.first_time_user.model.OrderRequest;
import com.example.first_time_user.model.PromotionRequest;
import com.example.first_time_user.model.PromotionResponse;
import com.example.first_time_user.service.FirstPromotionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/promotions/first-time")
@AllArgsConstructor
public class FirstController {
    private final FirstPromotionService promotionService;

    @PostMapping("/reserve")
    public PromotionResponse reserve(
            @RequestBody PromotionRequest req) {

        return promotionService.apply(
                req.getUserId(),
                req.getOrderId()
        );
    }

    @PostMapping("/confirm")
    public void confirm(@RequestBody OrderRequest req) {
        promotionService.confirm(req.getOrderId());
    }

    @PostMapping("/rollback")
    public void rollback(@RequestBody OrderRequest req) {
        promotionService.rollback(req.getOrderId());
    }
}
