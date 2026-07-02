package com.telstraacademy.portfolioalerts.controller;


import com.telstraacademy.portfolioalerts.service.StockPriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockPriceService stockService;

    @GetMapping("/{ticker}")
    public Double getStockPrice(@PathVariable String ticker) {
        return stockService.getPrice(ticker);
    }
}

