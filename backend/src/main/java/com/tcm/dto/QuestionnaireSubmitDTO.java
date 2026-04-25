package com.tcm.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class QuestionnaireSubmitDTO {

    private String userName;
    private Integer age;
    private String gender;

    @NotEmpty(message = "答题答案不能为空")
    private List<AnswerDTO> answers;
}
