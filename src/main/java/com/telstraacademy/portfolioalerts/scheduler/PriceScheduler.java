package com.telstraacademy.portfolioalerts.scheduler;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.telstraacademy.portfolioalerts.kafka.event.StockPriceEvent;
import com.telstraacademy.portfolioalerts.kafka.producer.StockPriceProducer;
import com.telstraacademy.portfolioalerts.service.StockPriceService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PriceScheduler {

    
    private final StockPriceProducer producer;
    
    private final StockPriceService priceService;

    // ✅ Track stocks in system (can later fetch from DB)ASML,NESN,AAPL,AZN
    private final List<String> tickers = List.of(
            "AAPL"
    );

    /**
     * ✅ Runs every 10 seconds
     */
    @Scheduled(fixedRate = 60000)
    public void fetchAndPublishPrices() {

        System.out.println("⏱ Fetching stock prices...");

        for (String ticker : tickers) {

            try {
                Double price = priceService.getPrice(ticker);

                if (price == null) {
                    System.out.println("⚠️ Price not available for " + ticker);
                    continue;
                }
                System.out.println("⚠️ Price available for+++ " + ticker);
                StockPriceEvent event = new StockPriceEvent(ticker, price);
                System.out.println("⚠️ Price available for +++producer " + producer);
                // ✅ Send to Kafka
                if (producer != null) {
                	producer.send(event);
                }

            } catch (Exception ex) {
                System.out.println("❌ Error fetching price for " + ticker);
            }
        }
    }
}
