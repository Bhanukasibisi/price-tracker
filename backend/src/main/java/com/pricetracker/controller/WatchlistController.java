package com.pricetracker.controller;

import com.pricetracker.dto.WatchlistRequest;
import com.pricetracker.model.Watchlist;
import com.pricetracker.service.WatchlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/watchlist")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class WatchlistController {
    
    private final WatchlistService watchlistService;
    
    @GetMapping
    public ResponseEntity<List<Watchlist>> getUserWatchlist(Authentication authentication) {
        String email = authentication.getName();
        List<Watchlist> watchlist = watchlistService.getUserWatchlist(email);
        return ResponseEntity.ok(watchlist);
    }
    
    @PostMapping
    public ResponseEntity<Watchlist> addToWatchlist(@RequestBody WatchlistRequest request, Authentication authentication) {
        String email = authentication.getName();
        Watchlist watchlist = watchlistService.addToWatchlist(email, request);
        return ResponseEntity.ok(watchlist);
    }
    
    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> removeFromWatchlist(@PathVariable Long productId, Authentication authentication) {
        String email = authentication.getName();
        watchlistService.removeFromWatchlist(email, productId);
        return ResponseEntity.ok().build();
    }
}
