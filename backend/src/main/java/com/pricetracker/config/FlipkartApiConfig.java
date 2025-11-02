package com.pricetracker.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "flipkart.api")
@Data
public class FlipkartApiConfig {
    private String affiliateId;
    private String affiliateToken;
    private String baseUrl = "https://affiliate-api.flipkart.net/affiliate/api";
}
