package com.tist.xml;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public interface ExcelReader {
    static Workbook parseExcel(String fileName, InputStream inputStream) {
        Workbook workbook = null;
        try {
            if (Objects.requireNonNull(fileName).contains("xlsx")) {
                workbook = new XSSFWorkbook(inputStream);
            } else if (Objects.requireNonNull(fileName).contains("xls")) {
                workbook = new HSSFWorkbook(inputStream);
            }
            return workbook;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String ReadCell(Cell cell) {
        return String.valueOf(getCellFormatValue(cell));
    }

    static Object getCellFormatValue(Cell cell) {
        Object cellValue;
        if (cell != null) {
            switch (cell.getCellType()) {
                case NUMERIC:
                    double num = cell.getNumericCellValue();
                    if (num == (long) num) {
                        cellValue = String.valueOf((long) num);
                    } else {
                        cellValue = String.valueOf(num);
                    }
                    break;
                case FORMULA:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        cellValue = cell.getDateCellValue();
                    } else {
                        cellValue = String.valueOf(cell.getNumericCellValue());
                    }
                    break;
                case STRING:
                    cellValue = cell.getRichStringCellValue().getString();
                    break;
                default:
                    cellValue = "";
            }
        } else {
            cellValue = "";
        }
        return cellValue;
    }
}
