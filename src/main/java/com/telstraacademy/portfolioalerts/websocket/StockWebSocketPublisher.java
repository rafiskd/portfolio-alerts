package com.telstraacademy.portfolioalerts.websocket;


import com.telstraacademy.portfolioalerts.dto.response.PriceResponse;
import com.telstraacademy.portfolioalerts.kafka.event.StockPriceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StockWebSocketPublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public void publishPrice(StockPriceEvent event) {

        PriceResponse response = new PriceResponse(
                event.getTicker(),
                event.getPrice(),
                System.currentTimeMillis()
        );

        // ✅ Push to all subscribers
        messagingTemplate.convertAndSend("/topic/prices", response);

        System.out.println("📡 WebSocket Sent: " + response);
    }
}
