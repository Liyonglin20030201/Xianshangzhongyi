package com.tcm.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "judgment_rule")
public class JudgmentRule extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "constitution_id", nullable = false)
    private ConstitutionType constitutionType;

    @Column(name = "rule_name", nullable = false)
    private String ruleName;

    @Column(name = "rule_type")
    private String ruleType = "SCORE";

    @Column(name = "min_score")
    private Integer minScore = 0;

    @Column(name = "max_score")
    private Integer maxScore = 0;

    @Column(name = "rule_expression", columnDefinition = "TEXT")
    private String ruleExpression;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer priority = 0;

    @Column(name = "is_active")
    private Boolean isActive = true;
}
