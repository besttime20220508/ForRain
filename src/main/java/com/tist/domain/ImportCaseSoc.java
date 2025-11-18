package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.LogableOperation;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

// 發放資料
@Entity
@Table(name = "tist_import_case_soc")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class ImportCaseSoc extends AbstractEntity {

    private static final long serialVersionUID = 1L;

    /** 匯入年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 匯入月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /** 鄉鎮市區村里 */
    @Column(name = "city_village_")
    private String cityVillage;

    /** 個案編號 */
    @Column(name = "number_")
    private String number;

    /** 姓名 */
    @Column(name = "name_")
    private String name;

    /** 身分證字號 */
    @Column(name = "id_number_")
    private String idNumber;

    /** 出生日期 */
    @Column(name = "birthday_")
    private String birthday;

    /** 補助年月 */
    @Column(name = "subsidy_yyy_month_")
    private String subsidyYyyMonth;

    /** 金流狀況 */
    @Column(name = "status_")
    private String status;

    /** 補助金額 */
    @Column(name = "amount_")
    private String amount;

    /** 帳戶姓名 */
    @Column(name = "account_name_")
    private String accountName;

    /** 帳戶身分證號 */
    @Column(name = "account_id_number_")
    private String accountIdNumber;

    /** 局號 */
    @Column(name = "post_office_number_")
    private String postOfficeNumber;

    /** 帳號 */
    @Column(name = "post_office_account_")
    private String postOfficeAccount;

    /** 備註 */
    @Column(name = "remark_", length = 4000)
    private String remark;
}

