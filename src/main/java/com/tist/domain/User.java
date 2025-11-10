//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.tist.domain;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import com.tist.annotation.WriteOnly;
import com.tist.bean.json.View;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.validation.constraints.FieldMatch;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@ApiModel(
        description = "使用者資料"
)
@Entity
@Table(
        name = "tist_user"
)
@Inheritance(
        strategy = InheritanceType.JOINED
)
@DiscriminatorColumn(
        name = "type_",
        discriminatorType = DiscriminatorType.STRING,
        length = 20
)
@DiscriminatorValue("user")
@NamedEntityGraphs({@NamedEntityGraph(
        name = "with-department-roles",
        attributeNodes = {@NamedAttributeNode(
                value = "department",
                subgraph = "department-types"
        ), @NamedAttributeNode("roles")},
        subgraphs = {@NamedSubgraph(
                name = "department-types",
                attributeNodes = {@NamedAttributeNode("types")}
        )}
)})
@FieldMatch(
        first = "password",
        second = "passwordConfirm",
        message = "密碼與確認密碼內容不一致",
        groups = {Update.class}
)
@JsonFilter("exclude-write-only")
public class User extends AbstractEntity {
    private static final long serialVersionUID = -7660438179454711484L;
    @ApiModelProperty(
            value = "使用者帳號",
            required = true
    )
    @JsonView({View.Identity.class})
    @Column(
            name = "user_id_",
            length = 32,
            unique = true,
            nullable = false
    )
    private @Pattern(
            regexp = "[\\w.@\\-]+",
            groups = {Insert.class, Update.class}
    )
    @NotEmpty(
            groups = {Insert.class, Update.class}
    ) String userId;
    @ApiModelProperty("使用者所屬單位")
    @JsonView({View.Summary.class})
    @ManyToOne
    @JoinColumn(
            name = "depart_id_",
            foreignKey = @ForeignKey(
                    name = "fk_user_department"
            )
    )
    private Department department;
    @ApiModelProperty(
            value = "姓名",
            required = true
    )
    @JsonView({View.Identity.class})
    @Column(
            name = "name_",
            nullable = false
    )
    private @NotEmpty(
            groups = {Insert.class, Update.class}
    ) String name;
    @ApiModelProperty("密碼")
    @WriteOnly
    @Column(
            name = "password_"
    )
    private @NotEmpty(
            groups = {Insert.class}
    ) String password;
    @ApiModelProperty("確認密碼")
    @Transient
    private String passwordConfirm;
    @ApiModelProperty("電子信箱")
    @JsonView({View.Detail.class})
    @Column(
            name = "email_"
    )
    private @Email String email;
    @ApiModelProperty("手機號碼")
    @JsonView({View.Detail.class})
    @Column(
            name = "mobile_"
    )
    private String mobile;
    @ApiModelProperty("角色")
    @JsonView({View.Detail.class})
    @ManyToMany
    @JoinTable(
            name = "tist_user_role",
            joinColumns = {@JoinColumn(
                    name = "user_id_"
            )},
            inverseJoinColumns = {@JoinColumn(
                    name = "role_id_"
            )},
            uniqueConstraints = {@UniqueConstraint(
                    columnNames = {"user_id_", "role_id_"}
            )}
    )
    private Set<Role> roles = new HashSet();
    @ApiModelProperty(
            hidden = true
    )
    @Transient
    private List<String> roleIds;
    @ApiModelProperty(
            hidden = true
    )
    @JsonView({View.Detail.class})
    @Column(
            name = "change_password_date_"
    )
    private LocalDate changePasswordDate;
    @ApiModelProperty(
            hidden = true
    )
    @JsonView({View.Detail.class})
    @Column(
            name = "locked_time_"
    )
    private LocalDateTime lockedTime;
    @ApiModelProperty(
            hidden = true
    )
    @JsonView({View.Detail.class})
    @Column(
            name = "temp_password_"
    )
    private Boolean tempPassword;
    @ApiModelProperty(
            hidden = true
    )
    @JsonView({View.Detail.class})
    @Column(
            name = "last_login_time_"
    )
    private LocalDateTime lastLoginTime;
    @ApiModelProperty(
            hidden = true
    )
    @JsonView({View.Detail.class})
    @Column(
            name = "disabled_time_"
    )
    private LocalDateTime disabledTime;

    public User() {
    }

    public List<String> getRoleIds() {
        if (null == this.roleIds) {
            this.roleIds = (List) this.getRoles().stream().map(AbstractEntity::getId).collect(Collectors.toList());
        }

        return this.roleIds;
    }

    @JsonIgnore
    public String getRoleDescription() {
        String description = "";
        Set<Role> roles = this.getRoles();
        if (null != roles) {
            description = (String) roles.stream().map(Role::getName).collect(Collectors.joining(","));
        }

        return description;
    }

    public String getUserId() {
        return this.userId;
    }

    public Department getDepartment() {
        return this.department;
    }

    public String getName() {
        return this.name;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPasswordConfirm() {
        return this.passwordConfirm;
    }

    public String getEmail() {
        return this.email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public Set<Role> getRoles() {
        return this.roles;
    }

    public LocalDate getChangePasswordDate() {
        return this.changePasswordDate;
    }

    public LocalDateTime getLockedTime() {
        return this.lockedTime;
    }

    public Boolean getTempPassword() {
        return this.tempPassword;
    }

    public LocalDateTime getLastLoginTime() {
        return this.lastLoginTime;
    }

    public LocalDateTime getDisabledTime() {
        return this.disabledTime;
    }

    public void setUserId(final String userId) {
        this.userId = userId;
    }

    public void setDepartment(final Department department) {
        this.department = department;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void setPassword(final String password) {
        this.password = password;
    }

    public void setPasswordConfirm(final String passwordConfirm) {
        this.passwordConfirm = passwordConfirm;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public void setMobile(final String mobile) {
        this.mobile = mobile;
    }

    public void setRoles(final Set<Role> roles) {
        this.roles = roles;
    }

    public void setRoleIds(final List<String> roleIds) {
        this.roleIds = roleIds;
    }

    public void setChangePasswordDate(final LocalDate changePasswordDate) {
        this.changePasswordDate = changePasswordDate;
    }

    public void setLockedTime(final LocalDateTime lockedTime) {
        this.lockedTime = lockedTime;
    }

    public void setTempPassword(final Boolean tempPassword) {
        this.tempPassword = tempPassword;
    }

    public void setLastLoginTime(final LocalDateTime lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public void setDisabledTime(final LocalDateTime disabledTime) {
        this.disabledTime = disabledTime;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof User)) {
            return false;
        } else {
            User other = (User) o;
            if (!other.canEqual(this)) {
                return false;
            } else if (!super.equals(o)) {
                return false;
            } else {
                Object this$userId = this.userId;
                Object other$userId = other.userId;
                if (this$userId == null) {
                    if (other$userId != null) {
                        return false;
                    }
                } else if (!this$userId.equals(other$userId)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof User;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = super.hashCode();
        Object $userId = this.userId;
        result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
        return result;
    }

    public String toString() {
        return "User(userId=" + this.userId + ", name=" + this.name + ")";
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
     * 最後登入日期 (民國年月日 + 時分秒)  for jxls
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
