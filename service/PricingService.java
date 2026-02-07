package com.assignment3.hertzreservation.service;

import java.math.BigDecimal;

public class PricingService {

    public BigDecimal applyEmployeeDiscount(BigDecimal basePrice,
            BigDecimal discountPercentage) {

        // Step 1: calculate discount
        BigDecimal discountAmount = basePrice.multiply(discountPercentage);

        // Step 2: calculate final price
        BigDecimal finalPrice = basePrice.subtract(discountAmount);

        return finalPrice;
    }

}
