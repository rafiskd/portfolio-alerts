package com.telstraacademy.portfolioalerts.controller;


import com.telstraacademy.portfolioalerts.dto.response.PriceResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    // ✅ Example API (can expand later)
    @GetMapping("/summary")
    public String summary() {
        return "Portfolio Dashboard Loaded ✅";
    }

    // ✅ Placeholder for live data
    @GetMapping("/prices")
    public List<PriceResponse> livePrices() {
        return List.of();
    }
}

