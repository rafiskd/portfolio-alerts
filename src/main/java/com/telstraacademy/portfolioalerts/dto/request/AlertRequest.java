package com.telstraacademy.portfolioalerts.dto.request;


import lombok.Data;

@Data
public class AlertRequest {

    private String ticker;
    private Double upperLimit;
    private Double lowerLimit;
}

