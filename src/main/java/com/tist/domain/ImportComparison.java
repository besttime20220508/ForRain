package com.tist.domain;

import com.tist.domain.enum_package.ImportStatus;
import com.tist.domain.enum_package.ImportType;
import com.tist.domain.enum_package.ImportUnitType;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

/**
 * 匯入比對
 */
@Data
@Entity
@Table(name = "tist_import_comparison")
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
public class ImportComparison extends AbstractEntity {
    private static final long serialVersionUID = 8108045312280705853L;

    /** 匯入年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 匯入月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /**
     * 處室
     */
    @Column(name = "type_")
    private ImportUnitType type;

    /**
     * 中央撥款資料匯入
     */
    @Column(name = "step1_")
    private String step1 = "";

    /**
     * 戶政父母請求檔中央申請資料
     */
    @Column(name = "step2_")
    private String step2 = "";

    /**
     * 戶政父母匯入托補資料匯入
     */
    @Column(name = "step3_")
    private String step3 = "";

    /**
     * 戶政請求檔
     */
    @Column(name = "step4_")
    private String step4 = "";

    /**
     * 戶政資料匯入
     */
    @Column(name = "step5_")
    private String step5 = "";

    /**
     * 匯入資料比對
     */
    @Column(name = "step6_")
    private String step6 = "";

    /**
     * 發放作業
     */
    @Column(name = "step7_")
    private String step7 = "";
}
