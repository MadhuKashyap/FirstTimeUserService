package com.example.first_time_user.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PromotionResponse {

    private boolean applied;
    private int discountAmount;
    private String promoId;
    private String failureReason;

    public static PromotionResponse applied(
            String promoId, int discountAmount) {

        PromotionResponse res = new PromotionResponse();
        res.applied = true;
        res.promoId = promoId;
        res.discountAmount = discountAmount;
        return res;
    }

    public static PromotionResponse notApplied(
            String reason) {

        PromotionResponse res = new PromotionResponse();
        res.applied = false;
        res.failureReason = reason;
        res.discountAmount = 0;
        return res;
    }

    // getters & setters
}
