package com.tist.util;

import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

    public static void setCell(Sheet sheet, int rowIndex, int cellIndex, CellStyle cellStyle, Integer value) {
        if (value != null) {
            setCell(sheet, rowIndex, cellIndex, cellStyle, value + "");
        } else {
            setCell(sheet, rowIndex, cellIndex, cellStyle, "0");
        }
    }

    public static void setCell(Sheet sheet, int rowIndex, int cellIndex, CellStyle cellStyle, String value) {
        Row row = sheet.getRow(rowIndex);
        if (row == null) {
            row = sheet.createRow(rowIndex);
        }
        Cell cell = row.getCell(cellIndex);
        if (cell == null) {
            cell = row.createCell(cellIndex);
        }
        // 自適應行高
        row.setHeight((short) -1);
        if (value != null) {
            cell.setCellValue(value);
        } else {
            cell.setCellValue("");
        }
        cell.setCellStyle(cellStyle);
    }
}