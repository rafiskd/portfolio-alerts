package com.telstraacademy.portfolioalerts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExcelHoldingRow {

    private String ticker;
    private Integer quantity;
    private Double buyPrice;
}

