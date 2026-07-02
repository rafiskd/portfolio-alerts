package com.telstraacademy.portfolioalerts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@ComponentScan(basePackages = "com.telstraacademy.portfolioalerts")
public class PortfolioalertsApplication {

	public static void main(String[] args) {
		SpringApplication.run(PortfolioalertsApplication.class, args);
	}

}
