package com.telstraacademy.portfolioalerts.repository;


import com.telstraacademy.portfolioalerts.entity.Holding;
import com.telstraacademy.portfolioalerts.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HoldingRepository extends JpaRepository<Holding, Long> {

    // ✅ Get all holdings for a user
    List<Holding> findByUser(User user);

    // ✅ Find existing stock in portfolio
    Optional<Holding> findByUserAndTickerIgnoreCase(User user, String ticker);

    // ✅ Remove all holdings (optional)
    void deleteByUser(User user);
    
 // ✅ Remove all holdings (optional)
    void deleteByTicker(User user);
}

