package com.telstraacademy.portfolioalerts.dto.response;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class PortfolioUploadResponse {

    private int totalRows;
    private int insertedCount;
    private int updatedCount;
    private int failedCount;
    private List<String> errors = new ArrayList<>();
}
