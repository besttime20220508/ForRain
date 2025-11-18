package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.LogableOperation;
import com.tist.domain.enum_package.MonthType;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

// 戶政資料
@Entity
@Table(name = "tist_import_household_registration_soc")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class ImportHouseholdRegistrationSoc extends AbstractEntity {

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

    /** 遷入本市縣日期 */
    @Column(name = "move_in_city_date_")
    private String moveInCityDate;
}

