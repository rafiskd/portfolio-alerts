package com.telstraacademy.portfolioalerts.controller;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.telstraacademy.portfolioalerts.dto.response.PortfolioResponse;
import com.telstraacademy.portfolioalerts.dto.response.PortfolioUploadResponse;
import com.telstraacademy.portfolioalerts.service.PortfolioService;
import com.telstraacademy.portfolioalerts.service.PortfolioUploadService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/portfolio")
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioService portfolioService;
    private final PortfolioUploadService uploadService;

    // ✅ Get Portfolio with gain/loss
    @GetMapping
    public PortfolioResponse getPortfolio(Authentication auth) {
        return portfolioService.getPortfolio(auth.getName());
    }

    // ✅ Upload Excel file
    @PostMapping("/upload")
    public PortfolioUploadResponse uploadPortfolio(
            @RequestParam("file") MultipartFile file,
            Authentication auth) {

        return uploadService.uploadPortfolio(auth.getName(), file);
    }

    // ✅ Add holding manually
    @PostMapping("/add")
    public String addHolding(
            @RequestParam String ticker,
            @RequestParam int quantity,
            @RequestParam double buyPrice,
            Authentication auth) {

        portfolioService.addHolding(auth.getName(), ticker, quantity, buyPrice);
        return "Stock added ✅";
    }
    
    // ✅ Add holding manually
    @DeleteMapping("/delete")
    public String deleteHolding(
            @RequestParam String ticker,
            Authentication auth) {
        portfolioService.deleteHolding(auth.getName(), ticker);
        return "Stock added ✅";
    }
    
    // ✅ Add holding manually
    @PutMapping("/update")
    public String updateHolding(
            @RequestParam String ticker,
            @RequestParam int quantity,
            @RequestParam double buyPrice,
            Authentication auth) {
        portfolioService.updateHolding(auth.getName(), ticker, quantity, buyPrice);
        return "Stock added ✅";
    }
}

