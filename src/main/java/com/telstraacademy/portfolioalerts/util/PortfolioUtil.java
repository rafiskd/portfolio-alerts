package com.telstraacademy.portfolioalerts.util;


public class PortfolioUtil {

    private PortfolioUtil() {}

    public static double calculateValue(int qty, double price) {
        return qty * price;
    }

    public static double calculateGain(double currentValue, double cost) {
        return currentValue - cost;
    }

    public static double calculatePercent(double gain, double cost) {
        if (cost == 0) return 0;
        return (gain / cost) * 100;
    }
}
