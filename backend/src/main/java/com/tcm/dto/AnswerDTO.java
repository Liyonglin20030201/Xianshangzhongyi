package com.tcm.dto;

import lombok.Data;

import java.util.List;

@Data
public class AnswerDTO {

    private Long questionId;
    private Long optionId;
    private List<Long> optionIds;
    private Integer score;
}
