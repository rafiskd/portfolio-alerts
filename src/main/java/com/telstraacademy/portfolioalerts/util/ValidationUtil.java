package com.telstraacademy.portfolioalerts.util;


import com.telstraacademy.portfolioalerts.exception.ValidationException;

public class ValidationUtil {

    private ValidationUtil() {}

    public static void validateTicker(String ticker) {

        if (ticker == null || ticker.isBlank()) {
            throw new ValidationException("Ticker is required");
        }
    }

    public static void validateQuantity(Integer qty) {

        if (qty == null || qty <= 0) {
            throw new ValidationException("Quantity must be greater than 0");
        }
    }

    public static void validatePrice(Double price) {

        if (price == null || price <= 0) {
            throw new ValidationException("Price must be greater than 0");
        }
    }
}
