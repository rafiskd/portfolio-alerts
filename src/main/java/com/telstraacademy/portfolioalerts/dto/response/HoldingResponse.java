package com.telstraacademy.portfolioalerts.dto.response;


import lombok.Data;

@Data
public class HoldingResponse {

    private String ticker;
    private Integer quantity;
    private Double buyPrice;
    private Double currentPrice;
    private Double gain;
    private Double percentChange;
}

