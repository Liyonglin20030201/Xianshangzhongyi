package com.tcm.controller;

import com.tcm.common.Result;
import com.tcm.dto.ConstitutionResultDTO;
import com.tcm.dto.QuestionnaireSubmitDTO;
import com.tcm.service.JudgmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/questionnaire")
@RequiredArgsConstructor
public class QuestionnaireController {

    private final JudgmentService judgmentService;

    @PostMapping("/submit")
    public Result<ConstitutionResultDTO> submitQuestionnaire(@Valid @RequestBody QuestionnaireSubmitDTO submitDTO) {
        try {
            ConstitutionResultDTO result = judgmentService.judgeConstitution(
                    submitDTO.getUserName(),
                    submitDTO.getAge(),
                    submitDTO.getGender(),
                    submitDTO.getAnswers()
            );
            return Result.success("体质判定成功", result);
        } catch (Exception e) {
            return Result.error("体质判定失败: " + e.getMessage());
        }
    }
}
