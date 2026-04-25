package com.tcm.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "user_record")
public class UserRecord extends BaseEntity {

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "user_name")
    private String userName;

    private Integer age;

    private String gender;

    @Column(name = "total_score")
    private Integer totalScore = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "primary_constitution_id")
    private ConstitutionType primaryConstitution;

    @Column(name = "secondary_constitution_ids")
    private String secondaryConstitutionIds;

    @Column(columnDefinition = "JSON")
    private String answers;

    @Column(name = "report_content", columnDefinition = "TEXT")
    private String reportContent;
}
