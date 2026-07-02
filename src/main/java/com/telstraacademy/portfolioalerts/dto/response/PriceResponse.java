package com.telstraacademy.portfolioalerts.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PriceResponse {

    private String ticker;
    private Double price;
    private Long timestamp;
}

