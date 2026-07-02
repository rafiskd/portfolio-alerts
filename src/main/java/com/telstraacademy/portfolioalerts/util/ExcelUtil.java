package com.telstraacademy.portfolioalerts.util;


import com.telstraacademy.portfolioalerts.dto.ExcelHoldingRow;
import org.apache.poi.ss.usermodel.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtil {

    private ExcelUtil() {}

    public static List<ExcelHoldingRow> parsePortfolioFile(MultipartFile file) {

        List<ExcelHoldingRow> rows = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> iterator = sheet.iterator();

            // ✅ Skip header
            if (iterator.hasNext()) iterator.next();

            while (iterator.hasNext()) {

                Row row = iterator.next();

                if (isRowEmpty(row)) continue;

                String ticker = getString(row.getCell(0));
                Integer qty = getInt(row.getCell(1));
                Double price = getDouble(row.getCell(2));

                rows.add(new ExcelHoldingRow(ticker, qty, price));
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse Excel");
        }

        return rows;
    }


	private static boolean isRowEmpty(Row row) {
	
	    if (row == null) return true;
	
	    for (int i = 0; i < row.getLastCellNum(); i++) {
	
	        Cell cell = row.getCell(i);
	
	        if (cell != null && cell.getCellType() != CellType.BLANK) {
	            return false;
	        }
	    }
	
	    return true;
	}


    private static String getString(Cell cell) {
        if (cell == null) return null;
        return cell.toString().trim();
    }

    private static Integer getInt(Cell cell) {
        return cell == null ? null : (int) cell.getNumericCellValue();
    }

    private static Double getDouble(Cell cell) {
        return cell == null ? null : cell.getNumericCellValue();
    }
}

