package com.tist.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

/**
 * 延伸User，儲存自然人憑證
 */
@Entity
@Table(name = "tist_hcc_user")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
public class HCCUser extends AbstractEntity {

    private static final long serialVersionUID = 835423035205926326L;

    @ManyToOne
    @JoinColumn(
            name = "user_id_",
            foreignKey = @ForeignKey(
                    name = "fk_hccUser_user"
            )
    )
    private User user;
    /**
     * 自然人憑證pin_code
     */
    @JsonIgnore
    @Column(name = "pin_code_")
    private String pinCode;
    /**
     * 自然人憑證sernum
     */
    @JsonIgnore
    @Column(name = "sernum_")
    private String sernum;
    /**
     * 自然人憑證OID
     */
    @JsonIgnore
    @Column(name = "oid_code_")
    private String oidCode;
    /**
     * 是否停用自然人登入
     */
    @Column(name = "disable_pin_")
    private Boolean disablePin;

    /**
     * 健保卡登入密碼
     */
    @Column(name = "nhi_code_")
    private String nhiCode;

    /**
     * 健保卡ID
     */
    @Column(name = "nhi_id_")
    private String nhiId;

    /**
     * 健保卡身分證
     */
    @Column(name = "id_num_")
    private String idNum;

    /**
     * 是否停用健保卡登入
     */
    @Column(name = "disable_nhi_")
    private Boolean disableNhi;
}
