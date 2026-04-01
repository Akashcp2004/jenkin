package com.demo.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;

public class ExcelUtil {

    private final Sheet sheet;

    public ExcelUtil(String filePath, String sheetName) {
        try {
            InputStream fis = getClass().getClassLoader().getResourceAsStream(filePath);

            if (fis == null) {
                throw new RuntimeException("Excel file NOT found in classpath: " + filePath);
            }

            Workbook workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet NOT found: " + sheetName);
            }

        } catch (Exception e) {
            throw new RuntimeException("Unable to load Excel file: " + filePath, e);
        }
    }

    public String getCellData(int scenarioRowNum, int colNum) {

        int excelRowIndex = scenarioRowNum + 1;  // ✅ Because data starts from row index 2

        Row row = sheet.getRow(excelRowIndex);
        if (row == null) {
            throw new RuntimeException("Row not found in Excel: " + excelRowIndex);
        }

        Cell cell = row.getCell(colNum);
        if (cell == null) return "";

        return getCellValueAsString(cell);
    }

    private String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue().trim();

            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue());

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                return cell.getCellFormula();

            case BLANK:
                return "";

            default:
                return "";
        }
    }
}