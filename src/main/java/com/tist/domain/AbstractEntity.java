package com.tist.domain;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonView;
import com.tist.bean.json.View;
import com.tist.bean.validation.group.Update;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@ApiModel(description = "基礎型態")
@MappedSuperclass
@JsonAutoDetect(fieldVisibility = Visibility.ANY)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class AbstractEntity implements Serializable {

    private static final long serialVersionUID = 2698812789010477485L;

    @Getter
    @Setter
    @ApiModelProperty(value = "主鍵", required = true)
    @JsonView({View.Identity.class})
    @Id
    @Column(name = "id_", nullable = false, length = 32)
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid")
    private @NotEmpty(groups = {Update.class}) String id;

    @Getter
    @Setter
    @ApiModelProperty("建立者帳號")
    @Column(name = "create_user_id_", length = 32)
    private String createUserId;

    @Getter
    @Setter
    @ApiModelProperty("建立時間")
    @Column(name = "create_time_")
    private LocalDateTime createTime;

    @Getter
    @Setter
    @ApiModelProperty("修改者帳號")
    @Column(name = "modify_user_id_", length = 32)
    private String modifyUserId;

    @Getter
    @Setter
    @ApiModelProperty("修改時間")
    @JsonView({View.Detail.class})
    @Column(name = "modify_time_")
    private LocalDateTime modifyTime;

    @Getter
    @Setter
    @ApiModelProperty("是否停用")
    @JsonView({View.Summary.class})
    @Column(name = "disabled_")
    private Boolean disabled;

    @Getter
    @Setter
    @ApiModelProperty("備註")
    @JsonView({View.Detail.class})
    @Column(name = "note_", length = 4000)
    private String note;

    @Getter
    @Setter
    @ApiModelProperty("排序")
    @JsonView({View.Summary.class})
    @Column(name = "sort_")
    private Integer sort;

    @Getter
    @Setter
    @ApiModelProperty("是否要刪除")
    @Transient
    private Boolean deleted;

    @Getter
    @Setter
    @Transient
    private boolean modifyHook = true;

    @Getter
    @Setter
    @Transient
    private boolean createHook = true;

    @ApiModelProperty(hidden = true)
    @JsonIgnore
    @Transient
    public String getDisabledDescription() {
        return Boolean.TRUE.equals(this.disabled) ? "是" : "否";
    }

    public Boolean isDeleted() {
        return Objects.nonNull(this.deleted) && this.deleted;
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof AbstractEntity)) {
            return false;
        } else {
            AbstractEntity other = (AbstractEntity) o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof AbstractEntity;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        return result;
    }

    public String toString() {
        return "AbstractEntity(id=" + this.getId() + ")";
    }
}
