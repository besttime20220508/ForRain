package com.tist.repository;

import com.tist.domain.FileUpload;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Map;

/**
 * @author 柯伯昌
 */

@Repository
public interface FileUploadRepository extends BaseRepository<FileUpload, String> {

        @Query("SELECT f FROM FileUpload f " +
                        "WHERE (:department IS NULL OR f.department LIKE %:department%) " +
                        "AND (:description IS NULL OR f.description LIKE %:description%)")
        Page<FileUpload> queryAll(@Param("department") String department,
                        @Param("description") String description,
                        Pageable pageable);

        Page<FileUpload> findAll(Map<String, Object> conditions, Pageable pageable);
}
