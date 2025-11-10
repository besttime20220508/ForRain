package com.tist.domain;

import com.fasterxml.jackson.annotation.JsonView;
import com.tist.annotation.Logable;
import com.tist.bean.json.View;
import com.tist.domain.enum_package.LogableOperation;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

/**
 * @author 柯伯昌
 */
@Entity
@Table(name = "tist_file_upload")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class FileUpload extends AbstractEntity {

    private static final long serialVersionUID = 1L;

    /** 發布單位 */
    @Column(name = "department_", length = 64)
    private String department;

    /** 檔案說明 */
    @Column(name = "description_", length = 200)
    private String description;

    /** 附件檔案 */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "file_id_", foreignKey = @ForeignKey(name = "fk_fileupload_file"))
    private FileAttach file;
}
