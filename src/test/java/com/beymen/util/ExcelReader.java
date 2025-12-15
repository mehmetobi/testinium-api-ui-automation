package com.beymen.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;

public final class ExcelReader {
    private ExcelReader() {}

    public static String getCellOrDefault(String resourcePath, String sheetName, int row1, int col1, String fallback) {
        try (InputStream in = ExcelReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) return fallback;
            try (Workbook wb = new XSSFWorkbook(in)) {
                Sheet sh = wb.getSheet(sheetName);
                if (sh == null) return fallback;
                Row r = sh.getRow(row1 - 1);
                if (r == null) return fallback;
                Cell c = r.getCell(col1 - 1, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                if (c == null) return fallback;
                c.setCellType(CellType.STRING);
                String val = c.getStringCellValue();
                return val != null && !val.isBlank() ? val.trim() : fallback;
            }
        } catch (Exception e) {
            return fallback;
        }
    }
}
