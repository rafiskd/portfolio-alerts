package com.telstraacademy.portfolioalerts.util;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtil {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private DateTimeUtil() {}

    public static String now() {
        return LocalDateTime.now().format(FORMAT);
    }

    public static long currentTimestamp() {
        return System.currentTimeMillis();
    }
}
