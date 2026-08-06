package com.ai.tool.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;


import java.util.Map;
import java.util.Random;

@Component
public class CurrentPriceTool {

    private final Logger logger = LoggerFactory.getLogger(CurrentPriceTool.class);

    public record ProductPriceResponse(String productName, double price, String currency, boolean inStock) {
    }

    private static final Map<String, Double> BASE_PRICES = Map.of(
            "laptop", 55000.0,
            "mobile", 18000.0,
            "headphone", 2500.0,
            "keyboard", 1200.0,
            "monitor", 12000.0,
            "smartwatch", 4500.0
    );

    @Tool(description = "Get the current price of a product")
    public ProductPriceResponse getProductPrice(
            @ToolParam(description = "Name of the product, e.g. laptop, mobile, headphone") String productName) {

        logger.info("Fetching current price for product: {}", productName);

        Random random = new Random();
        String key = productName.toLowerCase();

        double basePrice = BASE_PRICES.getOrDefault(key, 5000.0 + random.nextInt(20000));
        double variation = basePrice * (0.9 + random.nextDouble() * 0.2); // ±10% fluctuation
        boolean inStock = random.nextInt(10) > 1; // ~80% chance in stock

        return new ProductPriceResponse(
                productName,
                Math.round(variation * 100) / 100.0,
                "INR",
                inStock
        );
    }
}

