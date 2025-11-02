package com.pricetracker.dto;

import lombok.Data;

import java.util.List;

@Data
public class AmazonSearchRequest {
    private String partnerTag;
    private String partnerType;
    private String marketplace;
    private String searchIndex;
    private String keywords;
    private String itemCount;
    private String itemPage;
    private List<String> resources;
    
    public AmazonSearchRequest(String partnerTag, String keywords) {
        this.partnerTag = partnerTag;
        this.partnerType = "Associates";
        this.marketplace = "www.amazon.in";
        this.searchIndex = "All";
        this.keywords = keywords;
        this.itemCount = "10";
        this.itemPage = "1";
        this.resources = List.of(
            "Images.Primary.Large",
            "ItemInfo.Title",
            "ItemInfo.Features",
            "ItemInfo.ByLineInfo",
            "Offers.Listings.Price",
            "Offers.Listings.Availability",
            "CustomerReviews.StarRating",
            "CustomerReviews.Count"
        );
    }
}
