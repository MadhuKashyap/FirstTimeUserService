package com.example.first_time_user.dao;
import com.example.first_time_user.pojo.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PromotionDao
        extends JpaRepository<Promotion, Long> {

    @Query("""
        SELECT p FROM Promotion p
        WHERE p.promoType = 'FIRST_TIME'
          AND p.status = 'ACTIVE'
          AND CURRENT_TIMESTAMP BETWEEN p.startTime AND p.endTime
    """)
    Optional<Promotion> findActiveFirstTimePromotion();
}
