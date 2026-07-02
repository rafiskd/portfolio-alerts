package com.telstraacademy.portfolioalerts.service;


import com.telstraacademy.portfolioalerts.dto.ExcelHoldingRow;
import com.telstraacademy.portfolioalerts.dto.response.PortfolioUploadResponse;
import com.telstraacademy.portfolioalerts.entity.Holding;
import com.telstraacademy.portfolioalerts.entity.User;
import com.telstraacademy.portfolioalerts.repository.HoldingRepository;
import com.telstraacademy.portfolioalerts.repository.UserRepository;
import com.telstraacademy.portfolioalerts.util.ExcelUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortfolioUploadService {

    private final UserRepository userRepo;
    private final HoldingRepository holdingRepo;

    public PortfolioUploadResponse uploadPortfolio(String email, MultipartFile file) {

        User user = userRepo.findByEmail(email).orElseThrow();

        List<ExcelHoldingRow> rows = ExcelUtil.parsePortfolioFile(file);

        PortfolioUploadResponse response = new PortfolioUploadResponse();
        response.setTotalRows(rows.size());

        for (ExcelHoldingRow row : rows) {

            Holding existing = holdingRepo
                    .findByUserAndTickerIgnoreCase(user, row.getTicker())
                    .orElse(null);

            if (existing != null) {
                existing.setQuantity(row.getQuantity());
                existing.setBuyPrice(row.getBuyPrice());
                holdingRepo.save(existing);
                response.setUpdatedCount(response.getUpdatedCount() + 1);
            } else {
                Holding h = new Holding();
                h.setUser(user);
                h.setTicker(row.getTicker());
                h.setQuantity(row.getQuantity());
                h.setBuyPrice(row.getBuyPrice());
                holdingRepo.save(h);
                response.setInsertedCount(response.getInsertedCount() + 1);
            }
        }
        return response;
    }
}
