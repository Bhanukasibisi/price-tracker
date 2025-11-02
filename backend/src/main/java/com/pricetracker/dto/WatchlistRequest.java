package com.pricetracker.dto;

import lombok.Data;

@Data
public class WatchlistRequest {
    private Long productId;
    private Integer alertThreshold = 10;
}
