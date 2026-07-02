package com.telstraacademy.portfolioalerts.kafka.producer;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.telstraacademy.portfolioalerts.kafka.event.StockPriceEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class StockPriceProducer {

    private final KafkaTemplate<String, StockPriceEvent> kafkaTemplate;

    @Value("${app.kafka.topic.stock-price}")
    private String stockPriceTopic;

    public void send(StockPriceEvent event) {
        kafkaTemplate.send(stockPriceTopic, event.getTicker(), event);
    }
}
