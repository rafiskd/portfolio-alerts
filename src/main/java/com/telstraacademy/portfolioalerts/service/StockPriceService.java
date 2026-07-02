
package com.telstraacademy.portfolioalerts.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class StockPriceService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final RestTemplate restTemplate;

    private static final String CACHE_PREFIX = "stock::";

    @Value("${twelvedata.api.key}")
    private String apiKey;

    @Value("${twelvedata.api.base-url:https://api.twelvedata.com}")
    private String baseUrl;

    @CircuitBreaker(name = "twelveDataPriceService", fallbackMethod = "fallback")
    public Double getPrice(String ticker) {
    	
    	System.out.println("🌐 Calling API..."+ticker);
		
		/* if(true) { throw new RuntimeException("API Down"); } */
		 
        try {
            String cacheKey = CACHE_PREFIX + ticker;
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "apikey " + apiKey);
            headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            String url = UriComponentsBuilder
                    .fromHttpUrl(baseUrl)
                    .path("/price")
                    .queryParam("symbol", ticker)
                    .toUriString();

            ResponseEntity<TwelveDataPriceResponse> response =
                    restTemplate.exchange(url, HttpMethod.GET, entity, TwelveDataPriceResponse.class);

            TwelveDataPriceResponse body = response.getBody();

            if (body == null || body.getPrice() == null || body.getPrice().isBlank()) {
                throw new RuntimeException("Price not found for ticker: " + ticker);
            }

            double value = new BigDecimal(body.getPrice()).doubleValue();

            redisTemplate.opsForValue().set(cacheKey, value, 10, TimeUnit.MINUTES);

            return value;
        } catch (Exception ex) {
            throw new RuntimeException("Twelve Data API failed for ticker: " + ticker, ex);
        }
    }

    public Double fallback(String ticker, Throwable ex) {
       Object cached = redisTemplate.opsForValue().get(CACHE_PREFIX + ticker);

       if (cached != null) {
	        System.out.println("✅ CACHE HIT → " + ticker);
	        return (Double) cached;
       }

       System.out.println("❌ CACHE MISS → Fetching from API");
 
       if (cached instanceof Double d) {
            return d;
        }

        if (cached instanceof Number n) {
            return n.doubleValue();
        }

        return null;
    	
    }

    @Data
    public static class TwelveDataPriceResponse {
        private String price;
    }
}

