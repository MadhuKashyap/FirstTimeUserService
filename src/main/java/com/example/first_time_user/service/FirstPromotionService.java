package com.example.first_time_user.service;

import com.example.first_time_user.dao.FirstPromotionDao;
import com.example.first_time_user.dao.PromotionDao;
import com.example.first_time_user.model.PromotionResponse;
import com.example.first_time_user.pojo.PromoUsage;

import com.example.first_time_user.pojo.Promotion;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FirstPromotionService {

    private final FirstPromotionDao promoUsageRepository;
    private final PromotionDao promotionDao;

    public FirstPromotionService(
            FirstPromotionDao promoUsageRepository,
            PromotionDao promotionDao) {
        this.promoUsageRepository = promoUsageRepository;
        this.promotionDao = promotionDao;
    }

    /**
     * RESERVE phase
     */
    @Transactional
    public PromotionResponse apply(String userId, String orderId) {

        // 🔹 STEP 1: DB se active FIRST_TIME promo lao
        Promotion promo = promotionDao
                .findActiveFirstTimePromotion()
                .orElse(null);

        if (promo == null) {
            return PromotionResponse.notApplied("NO_ACTIVE_PROMO");
        }

        // 🔹 STEP 2: Exactly-once reserve
        PromoUsage usage = new PromoUsage();
        usage.setPromoId(promo.getPromoId());   // 👈 DB se
        usage.setUserId(userId);
        usage.setOrderId(orderId);
        usage.setStatus(PromoUsage.Status.RESERVED);

        try {
            promoUsageRepository.saveAndFlush(usage);
        } catch (DataIntegrityViolationException ex) {
            return PromotionResponse.notApplied("ALREADY_USED");
        }

        // 🔹 STEP 3: Discount bhi DB se
        return PromotionResponse.applied(
                promo.getPromoId(),
                promo.getDiscountAmount()
        );
    }

    /**
     * CONFIRM phase
     */
    @Transactional
    public void confirm(String orderId) {

        PromoUsage usage =
                promoUsageRepository.findByOrderId(orderId)
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "No reserved promo for order " + orderId));

        if (usage.getStatus() == PromoUsage.Status.CONFIRMED) {
            return;
        }

        usage.setStatus(PromoUsage.Status.CONFIRMED);
        promoUsageRepository.save(usage);
    }

    /**
     * ROLLBACK phase
     */
    @Transactional
    public void rollback(String orderId) {

        promoUsageRepository.deleteByOrderIdAndStatus(
                orderId,
                PromoUsage.Status.RESERVED
        );
    }
}
