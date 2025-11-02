package com.pricetracker.repository;

import com.pricetracker.model.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {
    List<Watchlist> findByUserIdAndIsActiveTrue(Long userId);
    
    Optional<Watchlist> findByUserIdAndProductId(Long userId, Long productId);
    
    boolean existsByUserIdAndProductId(Long userId, Long productId);
    
    @Query("SELECT w FROM Watchlist w WHERE w.isActive = true")
    List<Watchlist> findAllActiveWatchlists();
    
    @Query("SELECT w FROM Watchlist w WHERE w.user.id = :userId AND w.isActive = true ORDER BY w.addedAt DESC")
    List<Watchlist> findByUserIdOrderByAddedAtDesc(@Param("userId") Long userId);
}
