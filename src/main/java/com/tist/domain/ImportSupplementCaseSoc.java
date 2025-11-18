package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.LogableOperation;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

// 托補資料
@Entity
@Table(name = "tist_import_supplement_case_soc")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class ImportSupplementCaseSoc extends AbstractEntity {

    private static final long serialVersionUID = 1L;

    /** 匯入年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 匯入月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /** 戶籍鄉鎮市區 */
    @Column(name = "village_")
    private String village;

    /** 幼兒姓名 出生日期 */
    @Column(name = "name_")
    private String name;

    /** 幼兒身分證字號 */
    @Column(name = "id_number_")
    private String idNumber;

    /** 幼兒父親 */
    @Column(name = "name1_")
    private String name1;

    /** 幼兒母親 */
    @Column(name = "name2_")
    private String name2;

    /** 發放日期 */
    @Column(name = "release_date_")
    private String releaseDate;

    /** 補助年月 */
    @Column(name = "subsidy_yyy_month_")
    private String subsidyYyyMonth;

    /** 補助金額 */
    @Column(name = "amount_")
    private String amount;

    /** 補助起訖 */
    @Column(name = "subsidy_date_")
    private String subsidyDate;

    /** 帳戶身分證號 */
    @Column(name = "account_id_number_")
    private String accountIdNumber;

    /** 托育天數 */
    @Column(name = "days_")
    private String days;

    /** 領款人姓名 身分證字號 */
    @Column(name = "payment_name_")
    private String paymentName;

    /** 局號 帳號 */
    @Column(name = "post_office_account_")
    private String postOfficeAccount;
}

