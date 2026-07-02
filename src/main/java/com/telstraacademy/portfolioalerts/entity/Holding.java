package com.telstraacademy.portfolioalerts.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "holdings")
public class Holding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ticker;

    private Integer quantity;

    private Double buyPrice;

    // ✅ Many holdings belong to one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}

