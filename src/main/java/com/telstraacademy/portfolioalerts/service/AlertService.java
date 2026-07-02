package com.telstraacademy.portfolioalerts.service;


import com.telstraacademy.portfolioalerts.dto.request.AlertRequest;
import com.telstraacademy.portfolioalerts.entity.Alert;
import com.telstraacademy.portfolioalerts.entity.User;
import com.telstraacademy.portfolioalerts.repository.AlertRepository;
import com.telstraacademy.portfolioalerts.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlertService {

    private final AlertRepository alertRepo;
    private final UserRepository userRepo;

    public void createAlert(String email, AlertRequest request) {

        User user = userRepo.findByEmail(email).orElseThrow();

        Alert alert = new Alert();
        alert.setUser(user);
        alert.setTicker(request.getTicker());
        alert.setUpperLimit(request.getUpperLimit());
        alert.setLowerLimit(request.getLowerLimit());

        alertRepo.save(alert);
    }

    public List<Alert> getAlerts(String email) {

        User user = userRepo.findByEmail(email).orElseThrow();
        return alertRepo.findByUser(user);
    }
}
