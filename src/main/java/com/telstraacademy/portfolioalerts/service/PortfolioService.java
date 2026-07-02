package com.telstraacademy.portfolioalerts.service;


import com.telstraacademy.portfolioalerts.dto.response.*;
import com.telstraacademy.portfolioalerts.entity.Holding;
import com.telstraacademy.portfolioalerts.entity.User;
import com.telstraacademy.portfolioalerts.repository.HoldingRepository;
import com.telstraacademy.portfolioalerts.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortfolioService {

    private final HoldingRepository holdingRepo;
    private final UserRepository userRepo;
    private final StockPriceService priceService;

    public PortfolioResponse getPortfolio(String email) {

        User user = userRepo.findByEmail(email).orElseThrow();

        List<Holding> holdings = holdingRepo.findByUser(user);

        double totalCost = 0, totalValue = 0;

        List<HoldingResponse> responseList = holdings.stream().map(h -> {

            Double current = priceService.getPrice(h.getTicker());

            double cost = h.getQuantity() * h.getBuyPrice();
            double value = h.getQuantity() * (current != null ? current : 0);

            double gain = value - cost;
            double percent = (gain / cost) * 100;
            percent = Math.round(percent * 100.0) / 100.0;

            HoldingResponse r = new HoldingResponse();
            r.setTicker(h.getTicker());
            r.setQuantity(h.getQuantity());
            r.setBuyPrice(h.getBuyPrice());
            r.setCurrentPrice(current);
            r.setGain(gain);
            r.setPercentChange(percent);

            return r;

        }).toList();

        totalCost = responseList.stream().mapToDouble(
                r -> r.getQuantity() * r.getBuyPrice()).sum();

        totalValue = responseList.stream().mapToDouble(
                r -> r.getQuantity() * (r.getCurrentPrice() != null ? r.getCurrentPrice() : 0)).sum();

        PortfolioResponse response = new PortfolioResponse();
        response.setHoldings(responseList);
        response.setTotalCost(totalCost);
        response.setTotalValue(totalValue);
        response.setTotalGain(totalValue - totalCost);
        double totalPercent = ((totalValue - totalCost) / totalCost) * 100;
        response.setTotalPercent(Math.round(totalPercent * 100.0) / 100.0);

        return response;
    }

    public void addHolding(String email, String ticker, int qty, double price) {

        User user = userRepo.findByEmail(email).orElseThrow();

        Holding existing = holdingRepo
                .findByUserAndTickerIgnoreCase(user, ticker)
                .orElse(null);

        if (existing != null) {
            existing.setQuantity(qty);
            existing.setBuyPrice(price);
            holdingRepo.save(existing);
        } else {
            Holding h = new Holding();
            h.setUser(user);
            h.setTicker(ticker);
            h.setQuantity(qty);
            h.setBuyPrice(price);
            holdingRepo.save(h);
        }
    }
    
    public void deleteHolding(String ticker,String email) {

        User user = userRepo.findByEmail(email).orElseThrow();

        Holding existing = holdingRepo
                .findByUserAndTickerIgnoreCase(user, ticker)
                .orElse(null);

        if (existing != null) {
            
            holdingRepo.delete(existing);
        } 
    }
    
    public void updateHolding(String email, String ticker, int qty, double price) {

        User user = userRepo.findByEmail(email).orElseThrow();

        Holding existing = holdingRepo
                .findByUserAndTickerIgnoreCase(user, ticker)
                .orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity()+qty);
            existing.setBuyPrice((existing.getBuyPrice()+price)/2.0);
            holdingRepo.save(existing);
        } 
    }
}
