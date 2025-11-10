package com.tist.util;

import java.awt.image.BufferedImage;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.TextAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMerge;

import com.tist.domain.FileAttach;

public class WordUtils {
    public static void setCell(XWPFTable table, int rowIndex, int cellIndex, String value) {
        setCell(table, rowIndex, cellIndex, value, 12);
    }

    public static void setCell(XWPFTable table, int rowIndex, int cellIndex, String value, int size) {
        XWPFTableRow row = table.getRow(rowIndex);
        if (row == null) {
            row = table.createRow();
        }
        XWPFTableCell cell = row.getCell(cellIndex);
        if (cell == null) {
            cell = row.createCell();
        }
        if (value != null) {
            XWPFParagraph para;
            if (cell.getParagraphs().isEmpty()) {
                para = cell.addParagraph();
            } else {
                para = cell.getParagraphs().get(0);
            }
            para.setVerticalAlignment(TextAlignment.CENTER);
            XWPFRun run = para.createRun();
            run.setText(value);
            run.setFontSize(size);
            run.setFontFamily("標楷體");
        } else {
            cell.setText("");
        }
    }

    public static void replaceWordCheckboxForString(XWPFDocument document, String placeholder, String value, int length) {
        String[] words = value.split("\\|");
        for (int i = 0; i <= length; i++) {
            boolean isTrue = false;
            for (int j = 0; j < words.length; j++) {
                if (words[j].equals(String.format("%02d", i))) {
                    isTrue = true;
                    break;
                }
            }
            if (isTrue) {
                replaceWordText(document, placeholder + String.format("%02d", i), "■");
            } else {
                replaceWordText(document, placeholder + String.format("%02d", i), "□");
            }
        }
    }

    public static void replaceWordCheckbox(XWPFDocument document, String placeholder, Boolean value) {
        if (value == null) {
            value = false;
        }
        if (value) {
            replaceWordText(document, placeholder, "■");
        } else {
            replaceWordText(document, placeholder, "□");
        }
    }

    public static void replaceWordCheckboxV(XWPFDocument document, String placeholder, Boolean value) {
        if (value == null) {
            value = false;
        }
        if (value) {
            replaceWordText(document, placeholder, "☑");
        } else {
            replaceWordText(document, placeholder, "□");
        }
    }

    public static void replaceWordCheckbox(XWPFDocument document, String placeholder, BigDecimal value, int length) {
        for (int i = 0; i < length; i++) {
            if (value != null && value.intValue() == i) {
                replaceWordText(document, placeholder + (i + 1), "■");
            } else {
                replaceWordText(document, placeholder + (i + 1), "□");
            }
        }
    }
    
    public static void replaceWordText(XWPFDocument document, String placeholder, String replacement) {
        replaceWordText(document, placeholder, replacement, 12);
    }

    public static void replaceWordText(XWPFDocument document, String placeholder, String replacement, int size) {
        if (replacement == null || replacement.equals("null")) {
            replacement = "";
        }

        placeholder = "$" + placeholder + "$";

        // System.out.println("placeholder: " + placeholder);
        // System.out.println("replacement: " + replacement);
        // 遍歷所有段落，查找並替換占位符
        for (XWPFParagraph paragraph : document.getParagraphs()) {
            StringBuilder paragraphText = new StringBuilder();
            for (XWPFRun run : paragraph.getRuns()) {
                paragraphText.append(run.getText(0));
            }

            // 檢查拼接後的文字是否包含佔位符
            String fullText = paragraphText.toString();
            if (fullText.contains(placeholder)) {
                // 清除原有的 run
                for (XWPFRun run : paragraph.getRuns()) {
                    run.setText("", 0);
                }
                fullText = fullText.replace(placeholder, replacement);
                XWPFRun newRun = paragraph.createRun();
                newRun.setText(fullText);
                newRun.setFontSize(size);
                newRun.setFontFamily("標楷體");
            }
        }

        // 遍歷所有表格，查找並替換占位符
        for (XWPFTable table : document.getTables()) {
            for (XWPFTableRow row : table.getRows()) {
                for (XWPFTableCell cell : row.getTableCells()) {
                    for (XWPFParagraph paragraph : cell.getParagraphs()) {
                        StringBuilder paragraphText = new StringBuilder();
                        for (XWPFRun run : paragraph.getRuns()) {
                            paragraphText.append(run.getText(0));
                        }

                        // 檢查拼接後的文字是否包含佔位符
                        String fullText = paragraphText.toString();
                        if (fullText.contains(placeholder)) {
                            // 清除原有的 run
                            for (XWPFRun run : paragraph.getRuns()) {
                                run.setText("", 0);
                            }
                            fullText = fullText.replace(placeholder, replacement);
                            XWPFRun newRun = paragraph.createRun();
                            newRun.setText(fullText);
                            newRun.setFontSize(size);
                            newRun.setFontFamily("標楷體");
                        }
                    }        
                    for (XWPFTable _table : cell.getTables()) {
                        for (XWPFTableRow _row : _table.getRows()) {
                            for (XWPFTableCell _cell : _row.getTableCells()) {
                                for (XWPFParagraph _paragraph : _cell.getParagraphs()) {
                                    StringBuilder _paragraphText = new StringBuilder();
                                    for (XWPFRun _run : _paragraph.getRuns()) {
                                        _paragraphText.append(_run.getText(0));
                                    }

                                    // 檢查拼接後的文字是否包含佔位符
                                    String _fullText = _paragraphText.toString();
                                    if (_fullText.contains(placeholder)) {
                                        // 清除原有的 run
                                        for (XWPFRun _run : _paragraph.getRuns()) {
                                            _run.setText("", 0);
                                        }
                                        _fullText = _fullText.replace(placeholder, replacement);
                                        XWPFRun _newRun = _paragraph.createRun();
                                        _newRun.setText(_fullText);
                                        _newRun.setFontSize(size);
                                        _newRun.setFontFamily("標楷體");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        // System.out.println("");
    }

     public static void replaceWordPic(
        XWPFDocument document,
        List<FileAttach> photos,
        String placeholder,
        String dirpath
    ) {
        placeholder = "$" + placeholder + "$";
        if (photos == null) {
            photos = new ArrayList<>();
        }

        // 遍歷所有段落，查找並替換占位符
        for (XWPFParagraph paragraph : document.getParagraphs()) {
            StringBuilder paragraphText = new StringBuilder();
            for (XWPFRun run : paragraph.getRuns()) {
                paragraphText.append(run.getText(0));
            }

            // 檢查拼接後的文字是否包含佔位符
            String fullText = paragraphText.toString();
            if (fullText.contains(placeholder)) {
                // 清除原有的 run
                for (XWPFRun run : paragraph.getRuns()) {
                    run.setText("", 0);
                }
                fullText = fullText.replace(placeholder, "");

                for (FileAttach file : photos) {
                    if (file != null && file.getFile() == null) {
                        String path = Paths.get(dirpath, file.getPath()).toString();
                        try {
                            BufferedImage img = ImageIO.read(new java.io.File(path));
                            int imgWidth = img.getWidth();
                            int imgHeight = img.getHeight();

                            // 計算表格單元格的寬度，並將圖片設置為該寬度
                            // int tableWidth = table.getCTTbl().getTblGrid().getGridColArray(0).getW();
                            int widthInEMU = Units.toEMU(300);

                            // 計算圖片的高度，保持原始寬高比
                            double aspectRatio = (double) imgHeight / imgWidth;
                            int newHeightInEMU = (int) (widthInEMU * aspectRatio);

                            // 自動根據圖片類型設置圖片格式
                            String extension = file
                                .getPath()
                                .substring(file.getPath().lastIndexOf(".") + 1)
                                .toLowerCase();
                            int pictureType = XWPFDocument.PICTURE_TYPE_PNG;
                            if (extension.equals("jpeg") || extension.equals("jpg")) {
                                pictureType = XWPFDocument.PICTURE_TYPE_JPEG;
                            } else if (extension.equals("gif")) {
                                pictureType = XWPFDocument.PICTURE_TYPE_GIF;
                            } else if (extension.equals("bmp")) {
                                pictureType = XWPFDocument.PICTURE_TYPE_BMP;
                            }

                            // 插入圖片並設置寬高比
                            try (FileInputStream fis = new FileInputStream(path)) {
                                XWPFRun newRun = paragraph.createRun();
                                newRun.setText(file.getNote());
                                newRun.setFontSize(12);
                                newRun.setFontFamily("標楷體");
                                newRun.addPicture(fis, pictureType, path, widthInEMU, newHeightInEMU);
                            } catch (Exception ex) {
                                // pass
                            }
                        } catch (Exception ex) {
                            // pass
                        }                
                    }
                }
            }
        }

        // 遍歷所有表格，查找並替換占位符
        for (XWPFTable table : document.getTables()) {
            for (XWPFTableRow row : table.getRows()) {
                for (XWPFTableCell cell : row.getTableCells()) {
                    for (XWPFParagraph paragraph : cell.getParagraphs()) {
                        StringBuilder paragraphText = new StringBuilder();
                        for (XWPFRun run : paragraph.getRuns()) {
                            paragraphText.append(run.getText(0));
                        }

                        // 檢查拼接後的文字是否包含佔位符
                        String fullText = paragraphText.toString();
                        if (fullText.contains(placeholder)) {
                            // 清除原有的 run
                            for (XWPFRun run : paragraph.getRuns()) {
                                run.setText("", 0);
                            }
                            fullText = fullText.replace(placeholder, "");

                            for (FileAttach file : photos) {
                                if (file != null && file.getFile() == null) {
                                    String path = Paths.get(dirpath, file.getPath()).toString();
                                    try {
                                        BufferedImage img = ImageIO.read(new java.io.File(path));
                                        int imgWidth = img.getWidth();
                                        int imgHeight = img.getHeight();

                                        // 計算表格單元格的寬度，並將圖片設置為該寬度
                                        // int tableWidth = table.getCTTbl().getTblGrid().getGridColArray(0).getW();
                                        int widthInEMU = Units.toEMU(300);

                                        // 計算圖片的高度，保持原始寬高比
                                        double aspectRatio = (double) imgHeight / imgWidth;
                                        int newHeightInEMU = (int) (widthInEMU * aspectRatio);

                                        // 自動根據圖片類型設置圖片格式
                                        String extension = file
                                            .getPath()
                                            .substring(file.getPath().lastIndexOf(".") + 1)
                                            .toLowerCase();
                                        int pictureType = XWPFDocument.PICTURE_TYPE_PNG;
                                        if (extension.equals("jpeg") || extension.equals("jpg")) {
                                            pictureType = XWPFDocument.PICTURE_TYPE_JPEG;
                                        } else if (extension.equals("gif")) {
                                            pictureType = XWPFDocument.PICTURE_TYPE_GIF;
                                        } else if (extension.equals("bmp")) {
                                            pictureType = XWPFDocument.PICTURE_TYPE_BMP;
                                        }

                                        // 插入圖片並設置寬高比
                                        try (FileInputStream fis = new FileInputStream(path)) {
                                            XWPFRun newRun = paragraph.createRun();
                                            newRun.setText(file.getNote());
                                            newRun.setFontSize(12);
                                            newRun.setFontFamily("標楷體");
                                            newRun.addPicture(fis, pictureType, path, widthInEMU, newHeightInEMU);
                                        } catch (Exception ex) {
                                            // pass
                                        }
                                    } catch (Exception ex) {
                                        // pass
                                    }                
                                }
                            }
                        }
                    }
                }
            }
        }
        // System.out.println("");
    }

    public static void mergeWord(XWPFDocument mergedDocument, XWPFDocument document) {
        try {
            // 段落
            for (XWPFParagraph paragraph : document.getParagraphs()) {
                XWPFParagraph newParagraph = mergedDocument.createParagraph();
                newParagraph.getCTP().set(paragraph.getCTP());
            }

            // 表格
            for (XWPFTable table : document.getTables()) {
                XWPFTable newTable = mergedDocument.createTable();
                newTable.getCTTbl().set(table.getCTTbl());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void insertPageBreak(XWPFDocument document) {
        XWPFParagraph pageBreakParagraph = document.createParagraph();
        pageBreakParagraph.setPageBreak(true);
    }

    public static void mergeCellsVertically(XWPFTable table, int col, int fromRow, int toRow) {
        for (int rowIndex = fromRow; rowIndex <= toRow; rowIndex++) {
            XWPFTableCell cell = table.getRow(rowIndex).getCell(col);
            CTTcPr tcPr = cell.getCTTc().isSetTcPr() ? cell.getCTTc().getTcPr() : cell.getCTTc().addNewTcPr();
            CTVMerge vMerge = tcPr.isSetVMerge() ? tcPr.getVMerge() : tcPr.addNewVMerge();
            if (rowIndex == fromRow) {
                vMerge.setVal(STMerge.RESTART); // 開始合併
            } else {
                vMerge.setVal(STMerge.CONTINUE); // 持續合併
            }
        }
    }
}