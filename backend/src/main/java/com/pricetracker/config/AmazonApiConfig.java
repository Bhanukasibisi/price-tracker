package com.pricetracker.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "amazon.api")
@Data
public class AmazonApiConfig {
    private String accessKey;
    private String secretKey;
    private String associateTag;
    private String region = "us-east-1";
    private String endpoint = "https://webservices.amazon.com/paapi5/searchitems";
}
