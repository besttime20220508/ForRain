package com.tist.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;
import com.fasterxml.jackson.annotation.JsonView;
import com.tist.bean.json.View;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@ApiModel(description = "單位基本資料")
@Entity
@Data
@Table(name = "tist_department", indexes = {
        @Index(columnList = "left_"),
        @Index(columnList = "right_")})
@Inheritance(strategy = InheritanceType.JOINED)
@NamedEntityGraphs({@NamedEntityGraph(name = "with-all-references",
        attributeNodes = {
                @NamedAttributeNode("types"), @NamedAttributeNode("parent"), @NamedAttributeNode("city"), @NamedAttributeNode("town"), @NamedAttributeNode("village")})})
public class Department extends AbstractEntity implements NestedSetModel, SimpleAddress {

    private static final long serialVersionUID = -6757244366428698093L;

    @ApiModelProperty(value = "編號", required = true)
    @JsonView({View.Identity.class})
    @Column(name = "no_", unique = true, nullable = false)
    private @NotEmpty(groups = {Insert.class, Update.class}) String no;

    @ApiModelProperty(value = "名稱", required = true)
    @JsonView({View.Identity.class})
    @Column(name = "name_", nullable = false)
    private @NotEmpty(groups = {Insert.class, Update.class}) String name;

    @ApiModelProperty("階級")
    @Column(name = "level_")
    private Integer level;

    @ApiModelProperty("類型")
    @JsonView({View.Summary.class})
    @ElementCollection
    @CollectionTable(
            name = "tist_department_type",
            joinColumns = {@JoinColumn(name = "department_id_")},
            uniqueConstraints = {@UniqueConstraint(columnNames = {"department_id_", "type_"})})
    @Column(name = "type_")
    private List<DepartmentType> types = new ArrayList<>();

    @ApiModelProperty("上層單位")
    @JsonView({View.Detail.class})
    @ManyToOne
    @JoinColumn(name = "parent_id_",
            foreignKey = @ForeignKey(name = "fk_parent"))
    private Department parent;

    @ApiModelProperty("縣市")
    @JsonView({View.Summary.class})
    @ManyToOne
    @JoinColumn(name = "city_id_",
            foreignKey = @ForeignKey(name = "fk_city"))
    private CountryCode city;

    @ApiModelProperty("鄉鎮區")
    @JsonView({View.Summary.class})
    @ManyToOne
    @JoinColumn(name = "town_id_",
            foreignKey = @ForeignKey(
                    name = "fk_town"))
    private CountryCode town;

    @ApiModelProperty("村里")
    @JsonView({View.Detail.class})
    @ManyToOne
    @JoinColumn(name = "village_id_",
            foreignKey = @ForeignKey(
                    name = "fk_village"))
    private CountryCode village;

    @ApiModelProperty("地址")
    @JsonView({View.Detail.class})
    @Column(name = "address_")
    private String address;

    @ApiModelProperty("tree node left number")
    @Column(name = "left_")
    private Integer left;

    @ApiModelProperty("tree node right number")
    @Column(name = "right_")
    private Integer right;

    @ApiModelProperty(readOnly = true)
    @JsonProperty(access = Access.READ_ONLY)
    @Transient
    public String getTypeDescription() {
        return this.types != null ? this.types.stream().map(Enum::toString).collect(Collectors.joining(",")) : "";
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof Department)) {
            return false;
        } else {
            Department other = (Department) o;
            if (!other.canEqual(this)) {
                return false;
            } else if (!super.equals(o)) {
                return false;
            } else {
                Object this$no = this.no;
                Object other$no = other.no;
                if (this$no == null) {
                    if (other$no != null) {
                        return false;
                    }
                } else if (!this$no.equals(other$no)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Department;
    }

    public int hashCode() {
        boolean PRIME = true;
        int result = super.hashCode();
        Object $no = this.no;
        result = result * 59 + ($no == null ? 43 : $no.hashCode());
        return result;
    }

    public String toString() {
        return "Department(super=" + super.toString() + ", no=" + this.no + ", name=" + this.name + ")";
    }
}
