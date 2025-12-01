package com.tist.domain;

import com.tist.domain.enum_package.ImportStatus;
import com.tist.domain.enum_package.ImportType;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

/**
 * 匯入紀錄檔
 */
@Data
@Entity
@Table(name = "tist_import_log")
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
public class ImportLog extends AbstractEntity {
    private static final long serialVersionUID = 8108045312280705853L;

    /** 匯入年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 匯入月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /**
     * 匯入狀態
     */
    @Column(name = "status_")
    private ImportStatus status;

    /**
     * 預計匯入筆數
     */
    @Column(name = "expect_import_")
    private int expectImport;

    /**
     * 實際匯入筆數
     */
    @Column(name = "actual_import")
    private int actualImport;

    /**
     * 匯入檔案類型
     */
    @Column(name = "type_")
    private ImportType type;

    /**
     * 執行人員
     */
    @ManyToOne
    @JoinColumn(
            name = "imp_user_id_",
            foreignKey = @ForeignKey(name = "fk_imp_user")
    )
    private User impUser;

    /**
     * 錯誤檔
     */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "error_file_")
    private FileAttach attach;

    public String importInfo() {
        if (ImportStatus.匯入中.equals(status)) {
            return "共" + expectImport + "筆，" + ImportStatus.匯入中.name();
        }
        return "共" + expectImport + "筆，成功匯入" + actualImport + "筆，失敗" + (expectImport - actualImport) + "筆";
    }
}
