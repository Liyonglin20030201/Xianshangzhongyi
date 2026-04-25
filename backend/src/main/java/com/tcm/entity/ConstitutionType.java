package com.tcm.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "constitution_type")
public class ConstitutionType extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String characteristics;

    @Column(columnDefinition = "TEXT")
    private String tendency;

    @Column(columnDefinition = "TEXT")
    private String adaptability;

    @Column(name = "is_default")
    private Boolean isDefault = false;

    @Column(name = "sort_order")
    private Integer sortOrder = 0;

    @OneToMany(mappedBy = "constitutionType", cascade = CascadeType.ALL)
    private List<JudgmentRule> judgmentRules = new ArrayList<>();

    @OneToMany(mappedBy = "constitutionType", cascade = CascadeType.ALL)
    private List<DietTherapy> dietTherapies = new ArrayList<>();
}
