package com.telstraacademy.portfolioalerts.kafka.consumer;


import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.telstraacademy.portfolioalerts.entity.Alert;
import com.telstraacademy.portfolioalerts.kafka.event.StockPriceEvent;
import com.telstraacademy.portfolioalerts.repository.AlertRepository;
import com.telstraacademy.portfolioalerts.service.EmailService;
import com.telstraacademy.portfolioalerts.websocket.StockWebSocketPublisher;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class AlertConsumer {

    private final AlertRepository alertRepo;
    private final EmailService emailService;
    private final StockWebSocketPublisher wsPublisher;

    @KafkaListener(topics = "stock-price-topic", groupId = "portfolio-group")
    @Transactional
    public void consume(StockPriceEvent event) {

        System.out.println("📥 Received from Kafka: " + event);

        // ✅ 1. Push real-time update to UI
        wsPublisher.publishPrice(event);

        // ✅ 2. Check alert conditions
        List<Alert> alerts = alertRepo.findAll();

        for (Alert alert : alerts) {

            if (!alert.getTicker().equalsIgnoreCase(event.getTicker())) {
                continue;
            }

            double price = event.getPrice();

            String email = alert.getUser().getEmail();

            // ✅ Upper limit
            if (price >= alert.getUpperLimit() && !alert.isTriggered()) {
            	System.out.println("Email upper:");
                emailService.sendAlert(
                        email,
                        "🚀 Stock Alert: " + event.getTicker(),
                        "Price crossed upper limit: " + price
                );

                alert.setTriggered(true);
                alertRepo.save(alert);
            }

            // ✅ Lower limit
            if (price <= alert.getLowerLimit() && !alert.isTriggered()) {
            	System.out.println("Email Lower:");
                emailService.sendAlert(
                        email,
                        "🔻 Stock Drop Alert: " + event.getTicker(),
                        "Price dropped below lower limit: " + price
                );

                alert.setTriggered(true);
                alertRepo.save(alert);
            }

            // ✅ Reset trigger (important)
            if (price < alert.getUpperLimit() && price > alert.getLowerLimit()) {

                alert.setTriggered(false);
                alertRepo.save(alert);
            }
        }
    }
}
