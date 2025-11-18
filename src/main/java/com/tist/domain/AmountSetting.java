package com.tist.domain;

import com.tist.annotation.Logable;
import com.tist.domain.enum_package.AnnouncementType;
import com.tist.domain.enum_package.LogableOperation;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "tist_amount_setting")
@Data
@EqualsAndHashCode(callSuper = true, doNotUseGetters = true)
@ToString(callSuper = true, doNotUseGetters = true)
@Logable(LogableOperation.QUERY)
public class AmountSetting extends AbstractEntity {

        private static final long serialVersionUID = 1L;

        /** 年度 */
        @Column(name = "yyy_")
        private Integer yyy;

        /** 0-2歲金額 */
        @Column(name = "amount_soc_")
        private Long amountSoc;

        /** 2.1-6歲金額 */
        @Column(name = "amount_edu_")
        private Long amountEdu;
}
