package com.epsoft.trustme.excelUtils;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExcelReader {

    /**
     * Reads data from a specific sheet in a specific Excel file.
     * Row 0 = headers, Row 1+ = data
     *
     * @param filePath  path to .xlsx file
     * @param sheetName name of the sheet to read
     * @return List of rows, each row is Map<columnHeader, cellValue>
     */
    public static List<Map<String, String>> getData(String filePath, String sheetName) {

        List<Map<String, String>> data = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: '" + sheetName
                        + "' in file: " + filePath);
            }

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new RuntimeException("Header row missing in sheet: " + sheetName);
            }

            int colCount = headerRow.getPhysicalNumberOfCells();

            // Read headers from Row 0
            List<String> headers = new ArrayList<>();
            for (int c = 0; c < colCount; c++) {
                Cell cell = headerRow.getCell(c);
                headers.add(cell != null ? cell.toString().trim() : "col_" + c);
            }

            // Read data rows from Row 1 onwards
            int rowCount = sheet.getPhysicalNumberOfRows();
            for (int r = 1; r < rowCount; r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;

                Map<String, String> rowData = new LinkedHashMap<>();
                boolean hasData = false;

                for (int c = 0; c < colCount; c++) {
                    Cell cell = row.getCell(c);
                    String value = (cell != null) ? cell.toString().trim() : "";
                    rowData.put(headers.get(c), value);
                    if (!value.isEmpty()) hasData = true;
                }

                if (hasData) {
                    data.add(rowData);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel [" + filePath
                    + "] sheet [" + sheetName + "]: " + e.getMessage(), e);
        }

        return data;
    }

    /**
     * Reads ALL sheets from an Excel file.
     *
     * @param filePath path to .xlsx file
     * @return Map<sheetName, List<Map<header, value>>>
     */
    public static Map<String, List<Map<String, String>>> getAllSheets(String filePath) {

        Map<String, List<Map<String, String>>> allData = new LinkedHashMap<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            int sheetCount = workbook.getNumberOfSheets();

            for (int s = 0; s < sheetCount; s++) {
                String sheetName = workbook.getSheetName(s);
                List<Map<String, String>> sheetData = getData(filePath, sheetName);
                allData.put(sheetName, sheetData);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error reading all sheets from ["
                    + filePath + "]: " + e.getMessage(), e);
        }

        return allData;
    }
}