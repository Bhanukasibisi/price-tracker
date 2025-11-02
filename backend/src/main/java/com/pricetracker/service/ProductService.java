package com.pricetracker.service;

import com.pricetracker.dto.AmazonProductDto;
import com.pricetracker.dto.FlipkartProductDto;
import com.pricetracker.dto.ProductSearchDto;
import com.pricetracker.model.Product;
import com.pricetracker.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    
    private final AmazonApiService amazonApiService;
    private final FlipkartApiService flipkartApiService;
    private final ProductRepository productRepository;
    
    public List<ProductSearchDto> searchProducts(String keywords) {
        List<ProductSearchDto> allProducts = new ArrayList<>();
        
        // Search Amazon
        try {
            List<AmazonProductDto> amazonProducts = amazonApiService.searchProducts(keywords);
            List<ProductSearchDto> amazonSearchResults = amazonProducts.stream()
                .map(this::convertAmazonToSearchDto)
                .collect(Collectors.toList());
            allProducts.addAll(amazonSearchResults);
        } catch (Exception e) {
            log.error("Error searching Amazon products", e);
        }
        
        // Search Flipkart
        try {
            List<FlipkartProductDto> flipkartProducts = flipkartApiService.searchProducts(keywords);
            List<ProductSearchDto> flipkartSearchResults = flipkartProducts.stream()
                .map(this::convertFlipkartToSearchDto)
                .collect(Collectors.toList());
            allProducts.addAll(flipkartSearchResults);
        } catch (Exception e) {
            log.error("Error searching Flipkart products", e);
        }
        
        return allProducts;
    }
    
    @Transactional
    public Product saveOrUpdateProduct(ProductSearchDto productDto) {
        Optional<Product> existingProduct = productRepository.findByPlatformAndPlatformProductId(
            Product.Platform.valueOf(productDto.getPlatform()),
            productDto.getPlatformProductId()
        );
        
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            product.setCurrentPrice(productDto.getCurrentPrice());
            product.setOriginalPrice(productDto.getOriginalPrice());
            product.setDiscountPercentage(productDto.getDiscountPercentage());
            product.setIsAvailable(productDto.getIsAvailable());
            product.setRating(productDto.getRating());
            product.setReviewCount(productDto.getReviewCount());
            product.setAffiliateUrl(productDto.getAffiliateUrl());
            return productRepository.save(product);
        } else {
            Product newProduct = new Product();
            newProduct.setPlatform(Product.Platform.valueOf(productDto.getPlatform()));
            newProduct.setPlatformProductId(productDto.getPlatformProductId());
            newProduct.setName(productDto.getName());
            newProduct.setImageUrl(productDto.getImageUrl());
            newProduct.setProductUrl(productDto.getProductUrl());
            newProduct.setAffiliateUrl(productDto.getAffiliateUrl());
            newProduct.setCategory(productDto.getCategory());
            newProduct.setBrand(productDto.getBrand());
            newProduct.setCurrentPrice(productDto.getCurrentPrice());
            newProduct.setOriginalPrice(productDto.getOriginalPrice());
            newProduct.setDiscountPercentage(productDto.getDiscountPercentage());
            newProduct.setIsAvailable(productDto.getIsAvailable());
            newProduct.setRating(productDto.getRating());
            newProduct.setReviewCount(productDto.getReviewCount());
            return productRepository.save(newProduct);
        }
    }
    
    public List<ProductSearchDto> getDeals(Integer minDiscount) {
        List<Product> products = productRepository.findDealsByDiscount(minDiscount);
        return products.stream()
            .map(ProductSearchDto::fromProduct)
            .collect(Collectors.toList());
    }
    
    public List<ProductSearchDto> getActiveDeals() {
        List<Product> products = productRepository.findActiveDeals();
        return products.stream()
            .map(ProductSearchDto::fromProduct)
            .collect(Collectors.toList());
    }
    
    private ProductSearchDto convertAmazonToSearchDto(AmazonProductDto amazonProduct) {
        return ProductSearchDto.builder()
            .name(amazonProduct.getTitle())
            .platform("AMAZON")
            .platformProductId(amazonProduct.getAsin())
            .imageUrl(extractImageUrl(amazonProduct.getImages()))
            .productUrl(amazonProduct.getDetailPageURL())
            .affiliateUrl(amazonProduct.getDetailPageURL())
            .brand(amazonProduct.getBrand())
            .currentPrice(extractPrice(amazonProduct.getOffers()))
            .originalPrice(extractOriginalPrice(amazonProduct.getOffers()))
            .discountPercentage(calculateDiscountPercentage(amazonProduct.getOffers()))
            .isAvailable(true) // Assume available if returned by API
            .rating(extractRating(amazonProduct.getCustomerReviews()))
            .reviewCount(extractReviewCount(amazonProduct.getCustomerReviews()))
            .build();
    }
    
    private ProductSearchDto convertFlipkartToSearchDto(FlipkartProductDto flipkartProduct) {
        return ProductSearchDto.builder()
            .name(flipkartProduct.getTitle())
            .platform("FLIPKART")
            .platformProductId(flipkartProduct.getProductId())
            .imageUrl(flipkartProduct.getImageUrls())
            .productUrl(flipkartProduct.getProductUrl())
            .affiliateUrl(flipkartProduct.getProductUrl())
            .brand(flipkartProduct.getProductBrand())
            .currentPrice(parsePrice(flipkartProduct.getOffers()))
            .originalPrice(parseOriginalPrice(flipkartProduct.getOffers()))
            .discountPercentage(parseDiscountPercentage(flipkartProduct.getDiscountPercentage()))
            .isAvailable("true".equalsIgnoreCase(flipkartProduct.getInStock()))
            .rating(parseRating(flipkartProduct.getProductRating()))
            .reviewCount(null) // Not available in Flipkart API
            .build();
    }
    
    // Helper methods for extracting data from API responses
    private String extractImageUrl(String images) {
        // Parse image URL from Amazon response
        return images; // Simplified for now
    }
    
    private BigDecimal extractPrice(String offers) {
        // Parse current price from Amazon offers
        return BigDecimal.ZERO; // Simplified for now
    }
    
    private BigDecimal extractOriginalPrice(String offers) {
        // Parse original price from Amazon offers
        return BigDecimal.ZERO; // Simplified for now
    }
    
    private Integer calculateDiscountPercentage(String offers) {
        // Calculate discount percentage
        return 0; // Simplified for now
    }
    
    private Double extractRating(String customerReviews) {
        // Parse rating from customer reviews
        return 0.0; // Simplified for now
    }
    
    private Integer extractReviewCount(String customerReviews) {
        // Parse review count from customer reviews
        return 0; // Simplified for now
    }
    
    private BigDecimal parsePrice(String offers) {
        // Parse price from Flipkart offers
        return BigDecimal.ZERO; // Simplified for now
    }
    
    private BigDecimal parseOriginalPrice(String offers) {
        // Parse original price from Flipkart offers
        return BigDecimal.ZERO; // Simplified for now
    }
    
    private Integer parseDiscountPercentage(String discountPercentage) {
        try {
            return Integer.parseInt(discountPercentage.replace("%", ""));
        } catch (Exception e) {
            return 0;
        }
    }
    
    private Double parseRating(String productRating) {
        try {
            return Double.parseDouble(productRating);
        } catch (Exception e) {
            return 0.0;
        }
    }
}
