package com.pricetracker.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FlipkartProductDto {
    private String productId;
    private String title;
    private String productDescription;
    private String imageUrls;
    private String productUrl;
    private String productBrand;
    private String inStock;
    private String codAvailable;
    private String emiAvailable;
    private String discountPercentage;
    private String offers;
    private String categoryPath;
    private String availability;
    private String productRating;
    private String sizeVariants;
    private String colorVariants;
    private String productFamily;
    private String productBaseInfoV1;
    private String productShippingInfoV1;
    private String productSpecificationV1;
    private String productVariantGroupV1;
    private String productVariantV1;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductBaseInfo {
        private String productIdentifier;
        private String title;
        private String productDescription;
        private String imageUrls;
        private String productUrl;
        private String productBrand;
        private String inStock;
        private String codAvailable;
        private String emiAvailable;
        private String discountPercentage;
        private String offers;
        private String categoryPath;
        private String availability;
        private String productRating;
        private String sizeVariants;
        private String colorVariants;
        private String productFamily;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductShippingInfo {
        private String shippingCharges;
        private String estimatedDeliveryTime;
        private String sellerName;
        private String sellerAverageRating;
        private String sellerNoOfRatings;
        private String sellerNoOfReviews;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductSpecification {
        private String key;
        private String values;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductVariantGroup {
        private String title;
        private String productVariantV1;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductVariant {
        private String productId;
        private String title;
        private String productDescription;
        private String imageUrls;
        private String productUrl;
        private String productBrand;
        private String inStock;
        private String codAvailable;
        private String emiAvailable;
        private String discountPercentage;
        private String offers;
        private String categoryPath;
        private String availability;
        private String productRating;
        private String sizeVariants;
        private String colorVariants;
        private String productFamily;
    }
}