package com.pricetracker.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FlipkartSearchResponse {
    private String nextUrl;
    private String validTill;
    private String lastProductId;
    private List<FlipkartProductDto> productInfoList;
}
