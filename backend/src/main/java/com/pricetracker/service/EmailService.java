package com.pricetracker.service;

import com.pricetracker.model.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {
    
    private final JavaMailSender mailSender;
    
    @Value("${spring.mail.username}")
    private String fromEmail;
    
    public void sendPriceDropEmail(String toEmail, Product product, BigDecimal priceDrop, Integer percentageDrop) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("🔥 LOOT DEAL ALERT! " + product.getName());
            
            String emailBody = String.format("""
                🎉 Great news! A product you're watching has dropped in price!
                
                📦 Product: %s
                💰 Price Drop: ₹%s (%d%% off!)
                🏪 Platform: %s
                🔗 Buy Now: %s
                
                Don't miss out on this deal! Click the link above to purchase.
                
                Happy Shopping! 🛍️
                
                ---
                Price Tracker Team
                """, 
                product.getName(),
                priceDrop,
                percentageDrop,
                product.getPlatform().name(),
                product.getAffiliateUrl()
            );
            
            message.setText(emailBody);
            mailSender.send(message);
            
            log.info("Price drop email sent to {}", toEmail);
            
        } catch (Exception e) {
            log.error("Failed to send price drop email to {}", toEmail, e);
        }
    }
    
    public void sendWelcomeEmail(String toEmail, String userName) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Welcome to Price Tracker! 🎉");
            
            String emailBody = String.format("""
                Hi %s,
                
                Welcome to Price Tracker! 🎉
                
                You can now:
                ✅ Search for products across Amazon and Flipkart
                ✅ Add products to your watchlist
                ✅ Get notified when prices drop
                ✅ Discover amazing deals automatically
                
                Start by searching for products you want to track!
                
                Happy Shopping! 🛍️
                
                ---
                Price Tracker Team
                """, userName);
            
            message.setText(emailBody);
            mailSender.send(message);
            
            log.info("Welcome email sent to {}", toEmail);
            
        } catch (Exception e) {
            log.error("Failed to send welcome email to {}", toEmail, e);
        }
    }
}
