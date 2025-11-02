package com.pricetracker.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pricetracker.config.AmazonApiConfig;
import com.pricetracker.dto.AmazonProductDto;
import com.pricetracker.dto.AmazonSearchRequest;
import com.pricetracker.dto.AmazonSearchResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AmazonApiService {
    
    private final AmazonApiConfig amazonConfig;
    private final WebClient webClient;
    private final ObjectMapper objectMapper;
    
    public List<AmazonProductDto> searchProducts(String keywords) {
        try {
            AmazonSearchRequest request = new AmazonSearchRequest(amazonConfig.getAssociateTag(), keywords);
            String requestBody = objectMapper.writeValueAsString(request);
            
            String timestamp = DateTimeFormatter.ISO_INSTANT.format(Instant.now());
            String signature = createSignature(requestBody, timestamp);
            
            AmazonSearchResponse response = webClient.post()
                .uri(URI.create(amazonConfig.getEndpoint()))
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .header("X-Amz-Date", timestamp)
                .header("Authorization", "AWS4-HMAC-SHA256 " +
                    "Credential=" + amazonConfig.getAccessKey() + "/" + 
                    timestamp.substring(0, 8) + "/" + amazonConfig.getRegion() + 
                    "/ProductAdvertisingAPI/aws4_request, " +
                    "SignedHeaders=content-type;host;x-amz-date, " +
                    "Signature=" + signature)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(AmazonSearchResponse.class)
                .block();
            
            if (response != null && response.getSearchResult() != null) {
                return response.getSearchResult().getItems();
            }
            
            return List.of();
            
        } catch (WebClientResponseException e) {
            log.error("Amazon API error: {}", e.getResponseBodyAsString());
            return List.of();
        } catch (Exception e) {
            log.error("Error searching Amazon products", e);
            return List.of();
        }
    }
    
    public AmazonProductDto getProductDetails(String asin) {
        try {
            // For now, we'll use search with specific ASIN
            // In a full implementation, you'd use the GetItems operation
            List<AmazonProductDto> products = searchProducts(asin);
            return products.stream()
                .filter(p -> asin.equals(p.getAsin()))
                .findFirst()
                .orElse(null);
                
        } catch (Exception e) {
            log.error("Error getting Amazon product details for ASIN: {}", asin, e);
            return null;
        }
    }
    
    private String createSignature(String requestBody, String timestamp) {
        try {
            // This is a simplified signature creation
            // In production, you'd need to implement the full AWS Signature V4 algorithm
            String stringToSign = "POST\n" +
                "/paapi5/searchitems\n" +
                "\n" +
                "content-type:application/json\n" +
                "host:webservices.amazon.com\n" +
                "x-amz-date:" + timestamp + "\n" +
                "\n" +
                "content-type;host;x-amz-date\n" +
                sha256(requestBody);
            
            return hmacSha256(stringToSign, amazonConfig.getSecretKey());
            
        } catch (Exception e) {
            log.error("Error creating signature", e);
            return "";
        }
    }
    
    private String sha256(String input) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hash);
    }
    
    private String hmacSha256(String data, String key) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        mac.init(secretKeySpec);
        byte[] hash = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hash);
    }
}
