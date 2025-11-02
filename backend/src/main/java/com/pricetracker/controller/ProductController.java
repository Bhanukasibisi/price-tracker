package com.pricetracker.controller;

import com.pricetracker.dto.ProductSearchDto;
import com.pricetracker.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {
    
    private final ProductService productService;
    
    @GetMapping("/search")
    public ResponseEntity<List<ProductSearchDto>> searchProducts(@RequestParam String q) {
        List<ProductSearchDto> products = productService.searchProducts(q);
        return ResponseEntity.ok(products);
    }
    
    @GetMapping("/deals")
    public ResponseEntity<List<ProductSearchDto>> getDeals(@RequestParam(defaultValue = "30") Integer minDiscount) {
        List<ProductSearchDto> deals = productService.getDeals(minDiscount);
        return ResponseEntity.ok(deals);
    }
    
    @GetMapping("/active-deals")
    public ResponseEntity<List<ProductSearchDto>> getActiveDeals() {
        List<ProductSearchDto> activeDeals = productService.getActiveDeals();
        return ResponseEntity.ok(activeDeals);
    }
}
