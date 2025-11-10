package com.tist.domain;

import com.tist.domain.enum_package.OperationAction;
import com.tist.domain.enum_package.OperationMenu;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 操作異動紀錄
 *
 * @author MingYe
 */
@Entity
@Table(name = "tist_operation_log")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
public class OperationLog extends AbstractEntity {

    private static final long serialVersionUID = -8867994739617722523L;

    /**
     * ip位址
     */
    @Column(name = "remote_ip_")
    private String remoteIp;

    /**
     * 操作者姓名
     */
    @Column(name = "name_")
    private String name;

    /**
     * 操作者帳號
     */
    @Column(name = "user_id_")
    private String userId;

    /**
     * 單位名稱
     */
    @Column(name = "department_name_")
    private String departmentName;

    /**
     * 操作選單
     */
    @Column(name = "operation_menu_")
    private OperationMenu operationMenu;

    /**
     * 操作動作
     */
    @Column(name = "operation_action_")
    private OperationAction operationAction;
}
