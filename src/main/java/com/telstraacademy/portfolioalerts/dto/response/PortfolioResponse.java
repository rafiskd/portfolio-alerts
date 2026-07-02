package com.telstraacademy.portfolioalerts.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class PortfolioResponse {

    private List<HoldingResponse> holdings;

    private Double totalValue;
    private Double totalCost;
    private Double totalGain;
    private Double totalPercent;
}

