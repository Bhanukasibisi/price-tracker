package com.pricetracker.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pricetracker.config.FlipkartApiConfig;
import com.pricetracker.dto.FlipkartProductDto;
import com.pricetracker.dto.FlipkartSearchResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FlipkartApiService {
    
    private final FlipkartApiConfig flipkartConfig;
    private final WebClient webClient;
    private final ObjectMapper objectMapper;
    
    public List<FlipkartProductDto> searchProducts(String keywords) {
        try {
            String encodedKeywords = URLEncoder.encode(keywords, StandardCharsets.UTF_8);
            String searchUrl = flipkartConfig.getBaseUrl() + "/" + flipkartConfig.getAffiliateId() + 
                             "/search/json?query=" + encodedKeywords + "&resultCount=10";
            
            FlipkartSearchResponse response = webClient.get()
                .uri(searchUrl)
                .header("Fk-Affiliate-Id", flipkartConfig.getAffiliateId())
                .header("Fk-Affiliate-Token", flipkartConfig.getAffiliateToken())
                .header(HttpHeaders.ACCEPT, "application/json")
                .retrieve()
                .bodyToMono(FlipkartSearchResponse.class)
                .block();
            
            if (response != null && response.getProductInfoList() != null) {
                return response.getProductInfoList();
            }
            
            return List.of();
            
        } catch (WebClientResponseException e) {
            log.error("Flipkart API error: {}", e.getResponseBodyAsString());
            return List.of();
        } catch (Exception e) {
            log.error("Error searching Flipkart products", e);
            return List.of();
        }
    }
    
    public FlipkartProductDto getProductDetails(String productId) {
        try {
            String productUrl = flipkartConfig.getBaseUrl() + "/" + flipkartConfig.getAffiliateId() + 
                              "/product/json?id=" + productId;
            
            FlipkartProductDto response = webClient.get()
                .uri(productUrl)
                .header("Fk-Affiliate-Id", flipkartConfig.getAffiliateId())
                .header("Fk-Affiliate-Token", flipkartConfig.getAffiliateToken())
                .header(HttpHeaders.ACCEPT, "application/json")
                .retrieve()
                .bodyToMono(FlipkartProductDto.class)
                .block();
            
            return response;
            
        } catch (WebClientResponseException e) {
            log.error("Flipkart API error for product {}: {}", productId, e.getResponseBodyAsString());
            return null;
        } catch (Exception e) {
            log.error("Error getting Flipkart product details for ID: {}", productId, e);
            return null;
        }
    }
}
