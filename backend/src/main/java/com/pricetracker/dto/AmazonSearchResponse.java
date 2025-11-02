package com.pricetracker.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AmazonSearchResponse {
    private SearchResult searchResult;
    private List<Object> errors;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SearchResult {
        private String totalResultCount;
        private String searchURL;
        private List<AmazonProductDto> items;
    }
}
