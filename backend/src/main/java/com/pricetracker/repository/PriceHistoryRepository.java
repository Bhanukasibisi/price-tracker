package com.pricetracker.repository;

import com.pricetracker.model.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PriceHistoryRepository extends JpaRepository<PriceHistory, Long> {
    List<PriceHistory> findByProductIdOrderByTimestampDesc(Long productId);
    
    @Query("SELECT ph FROM PriceHistory ph WHERE ph.product.id = :productId AND ph.timestamp >= :since ORDER BY ph.timestamp DESC")
    List<PriceHistory> findByProductIdSince(@Param("productId") Long productId, @Param("since") LocalDateTime since);
    
    @Query("SELECT ph FROM PriceHistory ph WHERE ph.isDeal = true ORDER BY ph.timestamp DESC")
    List<PriceHistory> findRecentDeals();
    
    @Query("SELECT ph FROM PriceHistory ph WHERE ph.product.id = :productId ORDER BY ph.timestamp DESC LIMIT 1")
    PriceHistory findLatestByProductId(@Param("productId") Long productId);
}
