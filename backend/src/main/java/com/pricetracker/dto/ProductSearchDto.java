package com.pricetracker.dto;

import com.pricetracker.model.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchDto {
    private String id;
    private String name;
    private String platform;
    private String platformProductId;
    private String imageUrl;
    private String productUrl;
    private String affiliateUrl;
    private String category;
    private String brand;
    private BigDecimal currentPrice;
    private BigDecimal originalPrice;
    private Integer discountPercentage;
    private Boolean isAvailable;
    private Double rating;
    private Integer reviewCount;
    private String dealType;
    
    public static ProductSearchDto fromProduct(Product product) {
        return ProductSearchDto.builder()
            .id(product.getId().toString())
            .name(product.getName())
            .platform(product.getPlatform().name())
            .platformProductId(product.getPlatformProductId())
            .imageUrl(product.getImageUrl())
            .productUrl(product.getProductUrl())
            .affiliateUrl(product.getAffiliateUrl())
            .category(product.getCategory())
            .brand(product.getBrand())
            .currentPrice(product.getCurrentPrice())
            .originalPrice(product.getOriginalPrice())
            .discountPercentage(product.getDiscountPercentage())
            .isAvailable(product.getIsAvailable())
            .rating(product.getRating())
            .reviewCount(product.getReviewCount())
            .dealType(determineDealType(product.getDiscountPercentage()))
            .build();
    }
    
    private static String determineDealType(Integer discountPercentage) {
        if (discountPercentage == null) return "NO_DEAL";
        if (discountPercentage >= 50) return "LOOT_DEAL";
        if (discountPercentage >= 30) return "GOOD_DEAL";
        if (discountPercentage >= 10) return "REGULAR_DEAL";
        return "NO_DEAL";
    }
}
