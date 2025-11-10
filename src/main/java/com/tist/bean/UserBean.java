package com.tist.bean;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.constraints.Email;

import com.tist.domain.Role;

import lombok.Data;

@Data
public class UserBean {

    /** 據點行政區 */
    private String communityTown;
    /** 所屬單位名稱 */
    private String departmentName;

    /** 帳號 */
    private String userId;

    /** 姓名 */
    private String name;

    /** 公務電話 */
    private String mobile;

    /** 電子信箱 */
    private @Email String email;

    /** 角色 */
    private Set<Role> roles;

    /** 建立日期 */
    private LocalDateTime createTime;
    /** 最後登入日期 */
    private LocalDateTime lastLoginTime;
    /** 停用日期 */
    private LocalDateTime disabledTime;

    /** 取得角色名稱 for jxls */
    public String getRoleDescription() {
        String description = "";
        Set<Role> roles = this.getRoles();
        if (null != roles) {
            description = (String) roles.stream().map(Role::getName).collect(Collectors.joining(","));
        }

        return description;
    }

    /**
     * 新增日期 for jxls
     */
    public String getCreateTimeROC() {
        if (getCreateTime() == null) {
            return "";
        }
        // 民國年 = 西元年 - 1911
        int rocYear = getCreateTime().getYear() - 1911;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd");
        return rocYear + "/" + getCreateTime().format(formatter);
    }

    /**
     * 最後登入日期 (民國年月日 + 時分秒) for jxls
     */
    public String getLastLoginTimeROC() {
        if (getLastLoginTime() == null) {
            return "";
        }
        // 民國年 = 西元年 - 1911
        int rocYear = getLastLoginTime().getYear() - 1911;
        // ➤ 格式：MM/dd HH:mm:ss
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd HH:mm:ss");
        return rocYear + "/" + getLastLoginTime().format(formatter);
    }

    /**
     * 停用日期 for jxls
     */
    public String getDisabledTimeROC() {
        if (getDisabledTime() == null) {
            return "";
        }
        // 民國年 = 西元年 - 1911
        int rocYear = getDisabledTime().getYear() - 1911;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd");
        return rocYear + "/" + getDisabledTime().format(formatter);
    }
}
