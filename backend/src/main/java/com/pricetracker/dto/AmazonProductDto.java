package com.pricetracker.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AmazonProductDto {
    private String asin;
    private String title;
    private String detailPageURL;
    private String brand;
    private String color;
    private String size;
    private String itemDimensions;
    private String itemWeight;
    private String model;
    private String partNumber;
    private String publisher;
    private String studio;
    private String binding;
    private String edition;
    private String format;
    private String numberOfDiscs;
    private String numberOfIssues;
    private String numberOfItems;
    private String numberOfPages;
    private String numberOfTracks;
    private String operatingSystem;
    private String packageDimensions;
    private String packageQuantity;
    private String publicationDate;
    private String releaseDate;
    private String runningTime;
    private String theatricalReleaseDate;
    private String tradeInValue;
    private String upc;
    private String upcList;
    private String warranty;
    private String isAdultProduct;
    private String isAutographed;
    private String isEligibleForTradeIn;
    private String isMemorabilia;
    private String salesRank;
    private String totalNew;
    private String totalUsed;
    private String totalCollectible;
    private String totalRefurbished;
    private String editorialReviews;
    private String customerReviews;
    private String browseNodeInfo;
    private String images;
    private String itemInfo;
    private String offers;
    private String parentASIN;
    private String rentalOffers;
    private String variationSummary;
    private String variations;
    private String websites;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ItemInfo {
        private ByLineInfo byLineInfo;
        private Title title;
        private Features features;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ByLineInfo {
        private String brand;
        private String contributor;
        private String manufacturer;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Title {
        private String displayValue;
        private String label;
        private String locale;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Features {
        private String displayValues;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Offers {
        private String listings;
        private String summaries;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Listings {
        private Price price;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Price {
        private Amount amount;
        private String currency;
        private String displayAmount;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Amount {
        private BigDecimal amount;
        private String currency;
        private String displayAmount;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Images {
        private String primary;
        private String variants;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Image {
        private String height;
        private String width;
        private String url;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CustomerReviews {
        private String starRating;
        private String count;
    }
}