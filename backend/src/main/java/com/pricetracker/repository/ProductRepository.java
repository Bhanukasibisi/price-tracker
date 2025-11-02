package com.pricetracker.repository;

import com.pricetracker.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByPlatformAndPlatformProductId(Product.Platform platform, String platformProductId);
    
    @Query("SELECT p FROM Product p WHERE p.name ILIKE %:keyword% OR p.brand ILIKE %:keyword% OR p.category ILIKE %:keyword%")
    List<Product> searchByKeyword(@Param("keyword") String keyword);
    
    @Query("SELECT p FROM Product p WHERE p.discountPercentage >= :minDiscount ORDER BY p.discountPercentage DESC")
    List<Product> findDealsByDiscount(@Param("minDiscount") Integer minDiscount);
    
    @Query("SELECT p FROM Product p WHERE p.platform = :platform")
    List<Product> findByPlatform(@Param("platform") Product.Platform platform);
    
    @Query("SELECT p FROM Product p WHERE p.isAvailable = true AND p.discountPercentage >= 30 ORDER BY p.discountPercentage DESC")
    List<Product> findActiveDeals();
}
