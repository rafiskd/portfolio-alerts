package com.telstraacademy.portfolioalerts.repository;


import com.telstraacademy.portfolioalerts.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {

    Optional<Stock> findByTickerIgnoreCase(String ticker);
}

