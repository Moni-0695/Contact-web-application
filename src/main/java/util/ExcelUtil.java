package util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtil {
    private Sheet sheet;

    public ExcelUtil(String excelPath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(excelPath);
            Workbook workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            workbook.close();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Excel file: " + e.getMessage());
        }
    }

    public String getCellData(int row, int col) {
        Cell cell = sheet.getRow(row).getCell(col);
        return cell == null ? "" : cell.toString();
    }

    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }
}