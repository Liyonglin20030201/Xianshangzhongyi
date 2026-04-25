package com.tcm.dto;

import com.tcm.entity.ConstitutionType;
import com.tcm.entity.DietTherapy;
import lombok.Data;

import java.util.List;

@Data
public class ConstitutionResultDTO {

    private Long recordId;
    private Integer totalScore;

    private ConstitutionType primaryConstitution;
    private List<ConstitutionType> secondaryConstitutions;

    private List<DietTherapy> dietTherapies;

    private String reportContent;
}
