package com.pricetracker.service;

import com.pricetracker.dto.WatchlistRequest;
import com.pricetracker.model.Product;
import com.pricetracker.model.User;
import com.pricetracker.model.Watchlist;
import com.pricetracker.repository.ProductRepository;
import com.pricetracker.repository.UserRepository;
import com.pricetracker.repository.WatchlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WatchlistService {
    
    private final WatchlistRepository watchlistRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    
    public List<Watchlist> getUserWatchlist(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return watchlistRepository.findByUserIdAndIsActiveTrue(user.getId());
    }
    
    @Transactional
    public Watchlist addToWatchlist(String email, WatchlistRequest request) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productRepository.findById(request.getProductId())
            .orElseThrow(() -> new RuntimeException("Product not found"));
        
        // Check if already in watchlist
        if (watchlistRepository.existsByUserIdAndProductId(user.getId(), product.getId())) {
            throw new RuntimeException("Product already in watchlist");
        }
        
        Watchlist watchlist = new Watchlist();
        watchlist.setUser(user);
        watchlist.setProduct(product);
        watchlist.setAlertThreshold(request.getAlertThreshold());
        watchlist.setPriceWhenAdded(product.getCurrentPrice());
        
        return watchlistRepository.save(watchlist);
    }
    
    @Transactional
    public void removeFromWatchlist(String email, Long productId) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Watchlist watchlist = watchlistRepository.findByUserIdAndProductId(user.getId(), productId)
            .orElseThrow(() -> new RuntimeException("Product not in watchlist"));
        
        watchlist.setIsActive(false);
        watchlistRepository.save(watchlist);
    }
}
