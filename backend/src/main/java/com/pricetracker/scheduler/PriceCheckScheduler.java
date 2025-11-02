package com.pricetracker.scheduler;

import com.pricetracker.model.PriceHistory;
import com.pricetracker.model.Product;
import com.pricetracker.model.Watchlist;
import com.pricetracker.repository.PriceHistoryRepository;
import com.pricetracker.repository.ProductRepository;
import com.pricetracker.repository.WatchlistRepository;
import com.pricetracker.service.EmailService;
import com.pricetracker.service.NotificationService;
import com.pricetracker.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class PriceCheckScheduler {
    
    private final WatchlistRepository watchlistRepository;
    private final ProductRepository productRepository;
    private final PriceHistoryRepository priceHistoryRepository;
    private final ProductService productService;
    private final NotificationService notificationService;
    private final EmailService emailService;
    
    @Value("${price.drop.threshold}")
    private Integer priceDropThreshold;
    
    @Scheduled(cron = "${price.check.cron}")
    @Transactional
    public void checkPrices() {
        log.info("Starting scheduled price check...");
        
        List<Watchlist> activeWatchlists = watchlistRepository.findAllActiveWatchlists();
        log.info("Found {} active watchlists to check", activeWatchlists.size());
        
        for (Watchlist watchlist : activeWatchlists) {
            try {
                checkProductPrice(watchlist);
            } catch (Exception e) {
                log.error("Error checking price for product {} in watchlist {}", 
                    watchlist.getProduct().getId(), watchlist.getId(), e);
            }
        }
        
        log.info("Completed scheduled price check");
    }
    
    private void checkProductPrice(Watchlist watchlist) {
        Product product = watchlist.getProduct();
        
        // Get current price from API
        List<com.pricetracker.dto.ProductSearchDto> searchResults = 
            productService.searchProducts(product.getName());
        
        com.pricetracker.dto.ProductSearchDto currentProduct = searchResults.stream()
            .filter(p -> p.getPlatformProductId().equals(product.getPlatformProductId()))
            .findFirst()
            .orElse(null);
        
        if (currentProduct == null) {
            log.warn("Could not find current price for product {}", product.getId());
            return;
        }
        
        BigDecimal currentPrice = currentProduct.getCurrentPrice();
        BigDecimal previousPrice = product.getCurrentPrice();
        
        if (currentPrice == null || previousPrice == null) {
            return;
        }
        
        // Save price history
        PriceHistory priceHistory = new PriceHistory();
        priceHistory.setProduct(product);
        priceHistory.setPrice(currentPrice);
        priceHistory.setAffiliateUrl(currentProduct.getAffiliateUrl());
        
        // Check for price drop
        if (currentPrice.compareTo(previousPrice) < 0) {
            BigDecimal priceDrop = previousPrice.subtract(currentPrice);
            BigDecimal priceDropPercentage = priceDrop.divide(previousPrice, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
            
            priceHistory.setIsDeal(true);
            priceHistory.setDealType(determineDealType(priceDropPercentage.intValue()));
            
            // Check if drop meets user's threshold
            if (priceDropPercentage.intValue() >= watchlist.getAlertThreshold()) {
                createPriceDropNotification(watchlist, priceDrop, priceDropPercentage.intValue());
            }
        }
        
        priceHistoryRepository.save(priceHistory);
        
        // Update product with new price
        product.setCurrentPrice(currentPrice);
        product.setOriginalPrice(currentProduct.getOriginalPrice());
        product.setDiscountPercentage(currentProduct.getDiscountPercentage());
        product.setAffiliateUrl(currentProduct.getAffiliateUrl());
        productRepository.save(product);
    }
    
    private void createPriceDropNotification(Watchlist watchlist, BigDecimal priceDrop, Integer percentageDrop) {
        String title = "🔥 Price Drop Alert!";
        String message = String.format(
            "%s dropped by ₹%s (%d%%)! Current price: ₹%s",
            watchlist.getProduct().getName(),
            priceDrop,
            percentageDrop,
            watchlist.getProduct().getCurrentPrice()
        );
        
        // Create in-app notification
        notificationService.createNotification(
            watchlist.getUser(),
            title,
            message,
            com.pricetracker.model.Notification.NotificationType.PRICE_DROP,
            watchlist.getProduct().getId()
        );
        
        // Send email notification if enabled
        if (watchlist.getUser().getEmailNotificationsEnabled()) {
            emailService.sendPriceDropEmail(
                watchlist.getUser().getEmail(),
                watchlist.getProduct(),
                priceDrop,
                percentageDrop
            );
        }
    }
    
    private PriceHistory.DealType determineDealType(Integer discountPercentage) {
        if (discountPercentage >= 50) {
            return PriceHistory.DealType.LOOT_DEAL;
        } else if (discountPercentage >= 30) {
            return PriceHistory.DealType.GOOD_DEAL;
        } else {
            return PriceHistory.DealType.REGULAR_DEAL;
        }
    }
}
