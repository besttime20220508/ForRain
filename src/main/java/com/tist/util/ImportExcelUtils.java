package com.tist.util;

import org.apache.poi.ss.usermodel.*;

public class ImportExcelUtils {

    public static String getCellStringValue(Row row, int cellIndex) {
        Cell cell = row.getCell(cellIndex);
        if (cell != null) {
            return cell.toString() != null ? cell.toString() : "";
        }
        return "";
    }

    public static Integer getCellIntegerValue(Row row, int cellIndex) {
        Cell cell = row.getCell(cellIndex);
        if (cell != null) {
            return (int) cell.getNumericCellValue();
        }
        return 0;
    }

    public static Long getCellLongValue(Row row, int cellIndex) {
        Cell cell = row.getCell(cellIndex);
        if (cell != null) {
            return (long) cell.getNumericCellValue();
        }
        return 0L;
    }

    public static boolean checkRow(Row row) {
        boolean hasValue = false; // 用來判斷該列有沒有內容
        for (Cell cell : row) {
            String value = cell.toString().trim();
            if (!value.isEmpty()) {
                hasValue = true;
            }
        }
        return hasValue;
    }
}