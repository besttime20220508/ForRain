package com.tist.util;

import com.tist.domain.FileAttach;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

public class FileCheckUtil {

    public static void checkSingleFileExtension(FileAttach sourceFile) throws Exception {
        if (Objects.nonNull(sourceFile) && StringUtils.isNotBlank(sourceFile.getFile().getOriginalFilename())) {
            MultipartFile multipartFile = sourceFile.getFile();
            checkExtensionAndSize(multipartFile);
        }
    }

    public static void checkMultiFileExtension(List<FileAttach> sourceFiles) throws Exception {
        if (Objects.nonNull(sourceFiles) && !sourceFiles.isEmpty()) {
            for (FileAttach fileAttach : sourceFiles) {
                if (StringUtils.isNotBlank(fileAttach.getFile().getOriginalFilename())) {
                    MultipartFile multipartFile = fileAttach.getFile();
                    checkExtensionAndSize(multipartFile);
                }
            }
        }
    }

    public static void checkSingleImageFileExtension(FileAttach sourceFile) throws Exception {
        if (Objects.nonNull(sourceFile) && StringUtils.isNotBlank(sourceFile.getFile().getOriginalFilename())) {
            MultipartFile multipartFile = sourceFile.getFile();
            checkExtensionAndSizeForImageFile(multipartFile);
        }
    }

    public static void checkMultiImageFileExtension(List<FileAttach> sourceFiles) throws Exception {
        if (Objects.nonNull(sourceFiles) && !sourceFiles.isEmpty()) {
            for (FileAttach fileAttach : sourceFiles) {
                if (StringUtils.isNotBlank(fileAttach.getFile().getOriginalFilename())) {
                    MultipartFile multipartFile = fileAttach.getFile();
                    checkExtensionAndSizeForImageFile(multipartFile);
                }
            }
        }
    }

    private static void checkExtensionAndSize(MultipartFile multipartFile) throws Exception {
        String oriFileName = multipartFile.getOriginalFilename();
        String[] extensionRec = oriFileName.split("\\.");
        if (oriFileName.isEmpty() && extensionRec.length <= 1) { // 當使用者多按一次更多檔案而沒有添加檔案時 無須判斷
            return;
        }
        String extension = extensionRec[extensionRec.length - 1].toLowerCase();
        switch (extension) {
            case "pdf":
            case "doc":
            case "docx":
            case "odt":
            case "xls":
            case "xlsx":
            case "ods":
            case "jpg":
            case "jpeg":
            case "png":
                break;
            default:
                throw new Exception("上傳檔案副檔名不符合");
        }
        if (multipartFile.getSize() == 0L) {
            throw new Exception("禁止上傳檔案大小為0的檔案");
        } else if (multipartFile.getSize() > 10L * 1024 * 1024) {
            throw new Exception("禁止上傳大小超過10MB的檔案");
        }
    }

    private static void checkExtensionAndSizeForImageFile(MultipartFile multipartFile) throws Exception {
        String oriFileName = multipartFile.getOriginalFilename();
        String[] extensionRec = oriFileName.split("\\.");
        if (oriFileName.isEmpty() && extensionRec.length <= 1) { // 當使用者多按一次更多檔案而沒有添加檔案時 無須判斷
            return;
        }
        String extension = extensionRec[extensionRec.length - 1].toLowerCase();
        switch (extension) {
            case "jpg":
            case "jpeg":
            case "png":
                break;
            default:
                throw new Exception("上傳檔案副檔名不符合");
        }
        if (multipartFile.getSize() == 0L) {
            throw new Exception("禁止上傳檔案大小為0的檔案");
        } else if (multipartFile.getSize() > 10L * 1024 * 1024) {
            throw new Exception("禁止上傳大小超過10MB的檔案");
        }
    }
}
