package com.telstraacademy.portfolioalerts.controller;


import com.telstraacademy.portfolioalerts.dto.request.AlertRequest;
import com.telstraacademy.portfolioalerts.entity.Alert;
import com.telstraacademy.portfolioalerts.service.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
@RequiredArgsConstructor
public class AlertController {

    private final AlertService alertService;

    // ✅ Create alert
    @PostMapping
    public String createAlert(@RequestBody AlertRequest request,
                             Authentication auth) {

        alertService.createAlert(auth.getName(), request);
        return "Alert created ✅";
    }

    // ✅ Get user alerts
    @GetMapping
    public List<Alert> getAlerts(Authentication auth) {
        return alertService.getAlerts(auth.getName());
    }
}

