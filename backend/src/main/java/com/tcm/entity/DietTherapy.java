package com.tcm.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "diet_therapy")
public class DietTherapy extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "constitution_id", nullable = false)
    private ConstitutionType constitutionType;

    @Column(nullable = false)
    private String name;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String ingredients;

    @Column(columnDefinition = "TEXT")
    private String method;

    @Column(columnDefinition = "TEXT")
    private String effect;

    @Column(name = "suitable_crowd")
    private String suitableCrowd;

    private String taboo;

    @Column(name = "sort_order")
    private Integer sortOrder = 0;

    @Column(name = "is_recommended")
    private Boolean isRecommended = false;
}
