package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.LogableOperation;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

// 申請資料
@Entity
@Table(name = "tist_import_apply_case_soc")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class ImportApplyCaseSoc extends AbstractEntity {

    private static final long serialVersionUID = 1L;

    /** 匯入年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 匯入月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /** 鄉鎮市區 */
    @Column(name = "city_")
    private String city;

    /** 村里 */
    @Column(name = "village_")
    private String village;

    /** 個案編號 */
    @Column(name = "number_")
    private String number;

    /** 申請日期 */
    @Column(name = "apply_date_")
    private String applyDate;

    /** 案件狀態 */
    @Column(name = "status_")
    private String status;

    /** 兒童姓名 */
    @Column(name = "name_")
    private String name;

    /** 兒童ID */
    @Column(name = "id_number_")
    private String idNumber;

    /** 出生日期 */
    @Column(name = "birthday_")
    private String birthday;

    /** 核定日期 */
    @Column(name = "approval_date_")
    private String approvalDate;

    /** 核定結果 */
    @Column(name = "approval_result_")
    private String approvalResult;

    /** 核定不符合原因 */
    @Column(name = "approval_reason_")
    private String approvalReason;

    /** 核定子女 排行序 */
    @Column(name = "children_sort_")
    private String childrenSort;

    /** 申請人1姓名 */
    @Column(name = "name1_")
    private String name1;

    /** 申請人1-ID */
    @Column(name = "id_number1_")
    private String idNumber1;

    /** 申請人1聯絡電話 */
    @Column(name = "phone1_")
    private String phone1;

    /** 申請人2姓名 */
    @Column(name = "name2_")
    private String name2;

    /** 申請人2-ID */
    @Column(name = "id_number2_")
    private String idNumber2;

    /** 申請人2聯絡電話 */
    @Column(name = "phone2_")
    private String phone2;

    /** 金融機構 */
    @Column(name = "organization_")
    private String organization;

    /** 局號 */
    @Column(name = "post_office_number_")
    private String postOfficeNumber;

    /** 帳號 */
    @Column(name = "post_office_account_")
    private String postOfficeAccount;

    /** 領款人姓名 */
    @Column(name = "payment_name_")
    private String paymentName;

    /** 領款人ID */
    @Column(name = "payment_id_number_")
    private String paymentIdNumber;

    /** 核定年月起 */
    @Column(name = "approval_date_start_")
    private String approvalDateStart;

    /** 核定年月迄 */
    @Column(name = "approval_date_end_")
    private String approvalDateEnd;

    /** 核定金額 */
    @Column(name = "amount_")
    private String amount;

    /** 核定文號 */
    @Column(name = "approval_number_")
    private String approvalNumber;
}

