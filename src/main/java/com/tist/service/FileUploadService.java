package com.tist.service;

import com.tist.domain.FileUpload;
import com.tist.repository.FileUploadRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * @author 柯伯昌
 */
public interface FileUploadService extends AbstractEntityService<FileUpload, FileUploadRepository> {

    /**
     * 新增或更新檔案上傳資料
     */
    FileUpload fetchAndUpdateBy(FileUpload source);

    Page<FileUpload> queryAll(Map<String, String> conditions, Pageable pageable);

    List<FileUpload> queryAll(Map<String, String> conditions);
}
