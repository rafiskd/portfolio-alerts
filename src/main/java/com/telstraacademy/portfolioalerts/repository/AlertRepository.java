package com.telstraacademy.portfolioalerts.repository;


import com.telstraacademy.portfolioalerts.entity.Alert;
import com.telstraacademy.portfolioalerts.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    // ✅ Alerts per user
    List<Alert> findByUser(User user);

    // ✅ Alerts per stock
    List<Alert> findByTickerIgnoreCase(String ticker);
}

