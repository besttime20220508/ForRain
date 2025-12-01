package com.tist.domain;

import com.fasterxml.jackson.annotation.JsonView;
import com.tist.annotation.Logable;
import com.tist.bean.json.View;
import com.tist.domain.enum_package.CaseStatusType;
import com.tist.domain.enum_package.CaseSubType;
import com.tist.domain.enum_package.CaseSubsidyType;
import com.tist.domain.enum_package.CaseType;
import com.tist.domain.enum_package.GuardianTitleType;
import com.tist.domain.enum_package.LogableOperation;
import com.tist.domain.enum_package.MonthType;
import com.tist.domain.enum_package.ReviewType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tist_case_subsidy_record")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class CaseSubsidyRecord extends AbstractEntity {

    private static final long serialVersionUID = 1L;
    
    /** 案件 */
    @ManyToOne
    @JoinColumn(name = "case_id_")
    private Case caseData;
    
    /** 案件發放 */
    @ManyToOne
    @JoinColumn(name = "case_subsidy_id_")
    private CaseSubsidy caseSubsidyData;

    /** 金額 */
    @Column(name = "amount_")
    private Long amount;
    
    /** 鎖帳日期 */
    @Column(name = "locked_date_")
    private LocalDate lockedDate;
    
    /** 撥款日期 */
    @Column(name = "appropriation_date_")
    private LocalDate appropriationDate;

    /** 補助狀態 */
    @Column(name = "subsidy_status_")
    @Enumerated(EnumType.STRING)
    private CaseSubsidyType subsidyStatus;

    /** 發放月份 */
    @Column(name = "subsidy_yyy_")
    private Integer subsidyYyy;

    @Column(name = "subsidy_month_")
    @Enumerated(EnumType.STRING)
    private MonthType subsidyMonth;


    /** 專案狀態 */

    /** 案件類型 - 如果是線上申請 就是 檔案上傳 跟 mydata */
    @Column(name = "type_")
    @Enumerated(EnumType.STRING)
    private CaseType type;

    @Column(name = "sub_type_")
    @Enumerated(EnumType.STRING)
    private CaseSubType subType;

    /** 申請日期 */
    @Column(name = "apply_date_")
    private LocalDate applyDate;

    /** 線上申請案號 - 年月日+3碼流水號 */
    @Column(name = "number_")
    private Long number;

    /** 專案階段 */
    @Column(name = "status_")
    @Enumerated(EnumType.STRING)
    private CaseStatusType status;

    /** 補發年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 補發月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /** 專案註銷 */
    @Column(name = "is_cancel_")
    private Boolean isCancel;

    /** 註銷(申覆)說明 */
    @Column(name = "cancel_remark_", columnDefinition = "TEXT")
    private String cancelRemark;

    /** 備註 */
    @Column(name = "remark_", length = 4000)
    private String remark;

    /** 受補助幼童 */

    /** 姓名 */
    @Column(name = "name_")
    private String name;

    /** 身分證字號 */
    @Column(name = "id_number_")
    private String idNumber;

    /** 出生日期 */
    @Column(name = "birthday_")
    private LocalDate birthday;
    
    @Transient
    public Integer getAge() {
        LocalDate today = LocalDate.now();
        Integer age = today.getYear() - this.birthday.getYear();
        if (today.getMonthValue() < this.birthday.getMonthValue() ||
            (today.getMonthValue() == this.birthday.getMonthValue() &&
            today.getDayOfMonth() < this.birthday.getDayOfMonth())) {
            age--;
        }
        return age;
    }

    @Transient
    public Boolean isBirthdayPassed(int targetAge) {
        LocalDate today = LocalDate.now();
        LocalDate targetBirthday = birthday.plusYears(targetAge);
        return !today.isBefore(targetBirthday);
    }

    @Transient
    public CaseStatusType getCaseStatusType() {
        if (birthday == null) return null;

        Integer age = this.getAge();

        // 判斷是否已滿 2 歲生日（滿 2 足月）
        Boolean passed2Years = isBirthdayPassed(2);

        // 0 ~ 2 歲（未滿 2 歲）
        if (age < 2) {
            return CaseStatusType.第一階段;
        }

        // 2 歲剛到生日但未足月的情況（例如：2歲又 0.5 個月） → 還算 0-2
        if (age == 2 && !passed2Years) {
            return CaseStatusType.第一階段;
        }

        // 2.1 ~ 6歲（已滿 2 足月 且 未滿6）
        if ((age == 2 && passed2Years) || (age > 2 && age < 6)) {
            return CaseStatusType.第二階段;
        }

        return null;
    }
    

    @Transient
    public String getUnit() {
        if (status == CaseStatusType.第一階段) {
            return "社會局";
        } else if (status == CaseStatusType.第二階段) {
            return "教育局";
        }

        return "";
    }

    /** 性別 */
    @Column(name = "gender_")
    @Enumerated(EnumType.STRING)
    private Gender gender;

    /** 入籍本縣市日期 */
    @Column(name = "date_of_naturalization_")
    private LocalDate dateOfNaturalization;

    /** 非新竹市民眾 */
    @Column(name = "non_hsinchu_")
    private Boolean nonHsinchu = false;

    /**
     * 戶籍地址 - 縣市
     */
    @ManyToOne
    @JoinColumn(name = "registration_city_id_")
    private CountryCode registrationCity;

    /**
     * 戶籍地址 - 鄉鎮市區
     */
    @ManyToOne
    @JoinColumn(name = "registration_town_id_")
    private CountryCode registrationTown;

    /**
     * 戶籍地址 - 村里
     */
    @ManyToOne
    @JoinColumn(name = "registration_village_id_")
    private CountryCode registrationVillage;

    /**
     * 戶籍地址 - 鄰
     */
    @Column(name = "registration_lin_")
    private String registrationLin;

    /**
     * 戶籍地址 - 地址
     */
    @Column(name = "registration_address_")
    private String registrationAddress;

    @Transient
    public String getRegistrationAddressPrint() {
        String city = registrationCity != null ? registrationCity.getName() : "";
        String town = registrationTown != null ? registrationTown.getName() : "";
        String vill = registrationVillage != null ? registrationVillage.getName() : "";
        String lin = registrationLin != null ? registrationLin : "";
        String addr = registrationAddress != null ? registrationAddress : "";
        return city + town + vill + lin + "鄰" + addr;
    }

    /**
     * 聯絡地址 - 縣市
     */
    @ManyToOne
    @JoinColumn(name = "contact_city_id_")
    private CountryCode contactCity;

    /**
     * 聯絡地址 - 鄉鎮市區
     */
    @ManyToOne
    @JoinColumn(name = "contact_town_id_")
    private CountryCode contactTown;

    /**
     * 聯絡地址 - 村里
     */
    @ManyToOne
    @JoinColumn(name = "contact_village_id_")
    private CountryCode contactVillage;

    /**
     * 聯絡地址 - 鄰
     */
    @Column(name = "contact_lin_")
    private String contactLin;

    /**
     * 聯絡地址 - 地址
     */
    @Column(name = "contact_address_")
    private String contactAddress;

    @Transient
    public String getContactAddressPrint() {
        String city = contactCity != null ? contactCity.getName() : "";
        String town = contactTown != null ? contactTown.getName() : "";
        String vill = contactVillage != null ? contactVillage.getName() : "";
        String lin = contactLin != null ? contactLin : "";
        String addr = contactAddress != null ? contactAddress : "";
        return city + town + vill + lin + "鄰" + addr;
    }

    /** 監護人1 */

    /** 稱謂 */
    @Column(name = "name1_")
    private String name1;

    /** 身分證字號 */
    @Column(name = "id_number1_")
    private String idNumber1;

    /** 出生日期 */
    @Column(name = "birthday1_")
    private LocalDate birthday1;

    /** 性別 */
    @Column(name = "gender1_")
    @Enumerated(EnumType.STRING)
    private Gender gender1;

    /** 手機或聯絡電話 */
    @Column(name = "phone1_")
    private String phone1;

    /** 稱謂 */
    @Column(name = "title1_")
    @Enumerated(EnumType.STRING)
    private GuardianTitleType title1;

    /** 入籍本縣市日期 */
    @Column(name = "date_of_naturalization1_")
    private LocalDate dateOfNaturalization1;

    /** 電子信箱 */
    @Column(name = "email1_")
    private String email1;

    /** 非新竹市民眾 */
    @Column(name = "non_hsinchu1_")
    private Boolean nonHsinchu1 = false;

    /**
     * 戶籍地址 - 縣市
     */
    @ManyToOne
    @JoinColumn(name = "registration_city1_id_")
    private CountryCode registrationCity1;

    /**
     * 戶籍地址 - 鄉鎮市區
     */
    @ManyToOne
    @JoinColumn(name = "registration_town1_id_")
    private CountryCode registrationTown1;

    /**
     * 戶籍地址 - 村里
     */
    @ManyToOne
    @JoinColumn(name = "registration_village1_id_")
    private CountryCode registrationVillage1;

    /**
     * 戶籍地址 - 鄰
     */
    @Column(name = "registration_lin1_")
    private String registrationLin1;

    /**
     * 戶籍地址 - 地址
     */
    @Column(name = "registration_address1_")
    private String registrationAddress1;

    @Transient
    public String getRegistrationAddress1Print() {
        String city = registrationCity1 != null ? registrationCity1.getName() : "";
        String town = registrationTown1 != null ? registrationTown1.getName() : "";
        String vill = registrationVillage1 != null ? registrationVillage1.getName() : "";
        String lin = registrationLin1 != null ? registrationLin1 : "";
        String addr = registrationAddress1 != null ? registrationAddress1 : "";
        return city + town + vill + lin + "鄰" + addr;
    }

    /**
     * 聯絡地址 - 縣市
     */
    @ManyToOne
    @JoinColumn(name = "contact_city1_id_")
    private CountryCode contactCity1;

    /**
     * 聯絡地址 - 鄉鎮市區
     */
    @ManyToOne
    @JoinColumn(name = "contact_town1_id_")
    private CountryCode contactTown1;

    /**
     * 聯絡地址 - 村里
     */
    @ManyToOne
    @JoinColumn(name = "contact_village1_id_")
    private CountryCode contactVillage1;

    /**
     * 聯絡地址 - 鄰
     */
    @Column(name = "contact_lin1_")
    private String contactLin1;

    /**
     * 聯絡地址 - 地址
     */
    @Column(name = "contact_address1_")
    private String contactAddress1;

    @Transient
    public String getContactAddress1Print() {
        String city = contactCity1 != null ? contactCity1.getName() : "";
        String town = contactTown1 != null ? contactTown1.getName() : "";
        String vill = contactVillage1 != null ? contactVillage1.getName() : "";
        String lin = contactLin1 != null ? contactLin1 : "";
        String addr = contactAddress1 != null ? contactAddress1 : "";
        return city + town + vill + lin + "鄰" + addr;
    }

    /** 監護人2 */

    /** 稱謂 */
    @Column(name = "name2_")
    private String name2;

    /** 身分證字號 */
    @Column(name = "id_number2_")
    private String idNumber2;

    /** 出生日期 */
    @Column(name = "birthday2_")
    private LocalDate birthday2;

    /** 性別 */
    @Column(name = "gender2_")
    @Enumerated(EnumType.STRING)
    private Gender gender2;

    /** 手機或聯絡電話 */
    @Column(name = "phone2_")
    private String phone2;

    /** 稱謂 */
    @Column(name = "title2_")
    @Enumerated(EnumType.STRING)
    private GuardianTitleType title2;

    /** 入籍本縣市日期 */
    @Column(name = "date_of_naturalization2_")
    private LocalDate dateOfNaturalization2;

    /** 電子信箱 */
    @Column(name = "email2_")
    private String email2;

    /** 非新竹市民眾 */
    @Column(name = "non_hsinchu2_")
    private Boolean nonHsinchu2 = false;

    /**
     * 戶籍地址 - 縣市
     */
    @ManyToOne
    @JoinColumn(name = "registration_city2_id_")
    private CountryCode registrationCity2;

    /**
     * 戶籍地址 - 鄉鎮市區
     */
    @ManyToOne
    @JoinColumn(name = "registration_town2_id_")
    private CountryCode registrationTown2;

    /**
     * 戶籍地址 - 村里
     */
    @ManyToOne
    @JoinColumn(name = "registration_village2_id_")
    private CountryCode registrationVillage2;

    /**
     * 戶籍地址 - 鄰
     */
    @Column(name = "registration_lin2_")
    private String registrationLin2;

    /**
     * 戶籍地址 - 地址
     */
    @Column(name = "registration_address2_")
    private String registrationAddress2;

    @Transient
    public String getRegistrationAddress2Print() {
        String city = registrationCity2 != null ? registrationCity2.getName() : "";
        String town = registrationTown2 != null ? registrationTown2.getName() : "";
        String vill = registrationVillage2 != null ? registrationVillage2.getName() : "";
        String lin = registrationLin2 != null ? registrationLin2 : "";
        String addr = registrationAddress2 != null ? registrationAddress2 : "";
        return city + town + vill + lin + "鄰" + addr;
    }

    /**
     * 聯絡地址 - 縣市
     */
    @ManyToOne
    @JoinColumn(name = "contact_city2_id_")
    private CountryCode contactCity2;

    /**
     * 聯絡地址 - 鄉鎮市區
     */
    @ManyToOne
    @JoinColumn(name = "contact_town2_id_")
    private CountryCode contactTown2;

    /**
     * 聯絡地址 - 村里
     */
    @ManyToOne
    @JoinColumn(name = "contact_village2_id_")
    private CountryCode contactVillage2;

    /**
     * 聯絡地址 - 鄰
     */
    @Column(name = "contact_lin2_")
    private String contactLin2;

    /**
     * 聯絡地址 - 地址
     */
    @Column(name = "contact_address2_")
    private String contactAddress2;

    @Transient
    public String getContactAddress2Print() {
        String city = contactCity2 != null ? contactCity2.getName() : "";
        String town = contactTown2 != null ? contactTown2.getName() : "";
        String vill = contactVillage2 != null ? contactVillage2.getName() : "";
        String lin = contactLin2 != null ? contactLin2 : "";
        String addr = contactAddress2 != null ? contactAddress2 : "";
        return city + town + vill + lin + "鄰" + addr;
    }

    /** 領款資料 */

    /** 領款人姓名 */
    @Column(name = "payment_name_")
    private String paymentName;

    /** 身分證字號 */
    @Column(name = "payment_id_number_")
    private String paymentIdNumber;

    /** 郵局局號 */
    @Column(name = "post_office_number_")
    private String postOfficeNumber;

    /** 郵局帳號 */
    @Column(name = "post_office_account_")
    private String postOfficeAccount;

    /** 附件上傳 - 郵局封面 mydata申請這個必填，其他都鎖住不用填寫 */
    
    /** 監護人1身分證正面 */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "guardian1_id_card_front_id_", foreignKey = @ForeignKey(name = "fk_fileupload_guardian1_id_card_front"))
    private FileAttach guardian1IdCardFront;
    
    /** 監護人1身分證反面 */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "guardian1_id_card_back_id_", foreignKey = @ForeignKey(name = "fk_fileupload_guardian1_id_card_back"))
    private FileAttach guardian1IdCardBack;
    
    /** 監護人2身分證正面 */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "guardian2_id_card_front_id_", foreignKey = @ForeignKey(name = "fk_fileupload_guardian2_id_card_front"))
    private FileAttach guardian2IdCardFront;
    
    /** 監護人2身分證反面 */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "guardian2_id_card_back_id_", foreignKey = @ForeignKey(name = "fk_fileupload_guardian2_id_card_back"))
    private FileAttach guardian2IdCardBack;
    
    /** 郵局存摺封面 */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "passbook_cover_id_", foreignKey = @ForeignKey(name = "fk_fileupload_passbook_cover"))
    private FileAttach passbookCover;
    
    /** 詳細記事戶口名簿 */
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "household_register_id_", foreignKey = @ForeignKey(name = "fk_fileupload_household_register"))
    private FileAttach householdRegister;

    /** 案件初審 */

    /** 審核日期 */
    @Column(name = "review_date_")
    private LocalDate reviewDate;

    /** 申請審核 */
    @Column(name = "review_type_")
    @Enumerated(EnumType.STRING)
    private ReviewType reviewType;

    /** 補助(開始)年月 */
    @Column(name = "review_yyy_")
    private Integer reviewYyy;

    /** 補發月 */
    @Column(name = "review_month_")
    @Enumerated(EnumType.STRING)
    private MonthType reviewMonth;

    /** 補充說明 */
    @Column(name = "review_remark_", length = 4000)
    private String reviewRemark;

    /** 
     * 案件複審 
     * 紙本申請 【一般案件】 只有初審結束就是 完成審核
     * 其他 專案案件及兩個線上申辦都是需要初複審合的
     */

    /** 審核日期 */
    @Column(name = "review_final_date_")
    private LocalDate reviewFinalDate;

    /** 申請審核 */
    @Column(name = "review_final_type_")
    @Enumerated(EnumType.STRING)
    private ReviewType reviewFinalType;

    /** 補助(開始)年月 */
    @Column(name = "review_final_yyy_")
    private Integer reviewFinalYyy;

    /** 補發月 */
    @Column(name = "review_final_month_")
    @Enumerated(EnumType.STRING)
    private MonthType reviewFinalMonth;

    /** 補充說明 */
    @Column(name = "review_final_remark_", length = 4000)
    private String reviewFinalRemark;

}
