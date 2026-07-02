package com.telstraacademy.portfolioalerts.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ticker;

    private Double upperLimit;

    private Double lowerLimit;

    // ✅ Prevent duplicate email alerts
    private boolean triggered = false;

    // ✅ Many alerts belong to one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}

