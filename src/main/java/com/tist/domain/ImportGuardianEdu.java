package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.LogableOperation;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

// 監護人清單
@Entity
@Table(name = "tist_import_guardian_edu")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class ImportGuardianEdu extends AbstractEntity {

    private static final long serialVersionUID = 1L;

    /** 匯入年 */
    @Column(name = "yyy_")
    private Integer yyy;

    /** 匯入月 */
    @Column(name = "month_")
    @Enumerated(EnumType.STRING)
    private MonthType month;

    /** 統號 */
    @Column(name = "number_")
    private String number;

    /** 身分證字號 */
    @Column(name = "id_number_")
    private String idNumber;

    /** 姓名 */
    @Column(name = "name_")
    private String name;

    /** 出生日期 */
    @Column(name = "birthday_")
    private String birthday;

    /** 父身分證字號 */
    @Column(name = "id_number1_")
    private String idNumber1;

    /** 父姓名 */
    @Column(name = "name1_")
    private String name1;

    /** 母身分證字號 */
    @Column(name = "id_number2_")
    private String idNumber2;

    /** 母姓名 */
    @Column(name = "name2_")
    private String name2;
    
    /** 戶籍地址 */
    @Column(name = "village_code_")
    private String villageCode;
    
    /** 戶籍地址 */
    @Column(name = "village_")
    private String village;
    
    /** 戶籍地址 */
    @Column(name = "lin_")
    private String lin;
    
    /** 戶籍地址 */
    @Column(name = "lin_desc_")
    private String linDesc;

    /** 戶籍地址 */
    @Column(name = "addr")
    private String addr;

    /** 遷入日期 */
    @Column(name = "move_in_date_")
    private String moveInDate;

    /** 父遷入本市縣日期 */
    @Column(name = "move_in_city_date1_")
    private String moveInCityDate1;

    /** 母遷入本市縣日期 */
    @Column(name = "move_in_city_date2_")
    private String moveInCityDate2;

    /** 監護人身分證字號 */
    @Column(name = "id_number3_")
    private String idNumber3;

    /** 監護人姓名 */
    @Column(name = "name3_")
    private String name3;
}

