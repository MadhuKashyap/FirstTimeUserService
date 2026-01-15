package com.example.first_time_user.dao;

import com.example.first_time_user.pojo.PromoUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FirstPromotionDao extends JpaRepository<PromoUsage, Long> {
    Optional<PromoUsage>
    findByOrderId(String orderId);

    void deleteByOrderIdAndStatus(
            String orderId,
            PromoUsage.Status status
    );
}
