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
@Table(name = "tist_import_case_edu")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class ImportCaseEdu extends AbstractEntity {

    private static final long serialVersionUID = 1L;

    /** 匯入年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 匯入月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /** 行政區 */
    @Column(name = "village_")
    private String village;

    /** 幼兒姓名 */
    @Column(name = "name_")
    private String name;

    /** 幼兒身分證字號 */
    @Column(name = "id_number_")
    private String idNumber;

    /** 幼兒出生日期 */
    @Column(name = "birthday_")
    private String birthday;

    /** 撥款日期 */
    @Column(name = "release_date_")
    private String releaseDate;

    /** 金融機構名稱 */
    @Column(name = "organization_")
    private String organization;

    /** 金融機構代碼 */
    @Column(name = "organization_code_")
    private String organizationCode;

    /** 帳號 */
    @Column(name = "post_office_account_")
    private String postOfficeAccount;

    /** 受款人ID */
    @Column(name = "payment_id_number_")
    private String paymentIdNumber;

    /** 戶名(受款人) */
    @Column(name = "payment_name_")
    private String paymentName;

    /** 申請案號 */
    @Column(name = "number_")
    private String number;

    /** 申請日 */
    @Column(name = "apply_date_")
    private String applyDate;

    /** 類型 */
    @Column(name = "type_")
    private String type;

    /** 幼兒身分屬性 */
    @Column(name = "identity_")
    private String identity;

    /** 本次發放月份 2000/01 */
    @Column(name = "release_ym_")
    private String releaseYM;

    /** 發放金額 */
    @Column(name = "amount_")
    private String amount;

    /** 備註 */
    @Column(name = "remark_", length = 4000)
    private String remark;
}

