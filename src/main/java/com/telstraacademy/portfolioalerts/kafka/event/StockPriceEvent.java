package com.telstraacademy.portfolioalerts.kafka.event;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockPriceEvent {

    private String ticker;
    private Double price;
}

