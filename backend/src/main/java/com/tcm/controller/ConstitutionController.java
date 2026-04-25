package com.tcm.controller;

import com.tcm.common.Result;
import com.tcm.entity.ConstitutionType;
import com.tcm.entity.JudgmentRule;
import com.tcm.service.ConstitutionTypeService;
import com.tcm.service.JudgmentRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/constitutions")
@RequiredArgsConstructor
public class ConstitutionController {

    private final ConstitutionTypeService constitutionTypeService;
    private final JudgmentRuleService judgmentRuleService;

    @GetMapping
    public Result<List<ConstitutionType>> getAllConstitutions() {
        List<ConstitutionType> constitutions = constitutionTypeService.getAllConstitutions();
        return Result.success(constitutions);
    }

    @GetMapping("/{id}")
    public Result<ConstitutionType> getConstitutionById(@PathVariable Long id) {
        Optional<ConstitutionType> constitution = constitutionTypeService.getConstitutionById(id);
        return constitution.map(Result::success)
                .orElseGet(() -> Result.error("体质类型不存在"));
    }

    @GetMapping("/code/{code}")
    public Result<ConstitutionType> getConstitutionByCode(@PathVariable String code) {
        Optional<ConstitutionType> constitution = constitutionTypeService.getConstitutionByCode(code);
        return constitution.map(Result::success)
                .orElseGet(() -> Result.error("体质类型不存在"));
    }

    @PostMapping
    public Result<ConstitutionType> createConstitution(@RequestBody ConstitutionType constitution) {
        ConstitutionType saved = constitutionTypeService.saveConstitution(constitution);
        return Result.success("创建成功", saved);
    }

    @PutMapping("/{id}")
    public Result<ConstitutionType> updateConstitution(@PathVariable Long id, @RequestBody ConstitutionType constitution) {
        Optional<ConstitutionType> existing = constitutionTypeService.getConstitutionById(id);
        if (existing.isEmpty()) {
            return Result.error("体质类型不存在");
        }
        constitution.setId(id);
        ConstitutionType saved = constitutionTypeService.saveConstitution(constitution);
        return Result.success("更新成功", saved);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteConstitution(@PathVariable Long id) {
        constitutionTypeService.deleteConstitution(id);
        return Result.success();
    }

    @GetMapping("/{constitutionId}/rules")
    public Result<List<JudgmentRule>> getRulesByConstitution(@PathVariable Long constitutionId) {
        List<JudgmentRule> rules = judgmentRuleService.getRulesByConstitutionId(constitutionId);
        return Result.success(rules);
    }

    @GetMapping("/rules")
    public Result<List<JudgmentRule>> getAllRules() {
        List<JudgmentRule> rules = judgmentRuleService.getAllRules();
        return Result.success(rules);
    }

    @GetMapping("/rules/active")
    public Result<List<JudgmentRule>> getActiveRules() {
        List<JudgmentRule> rules = judgmentRuleService.getActiveRules();
        return Result.success(rules);
    }

    @GetMapping("/rules/{id}")
    public Result<JudgmentRule> getRuleById(@PathVariable Long id) {
        Optional<JudgmentRule> rule = judgmentRuleService.getRuleById(id);
        return rule.map(Result::success)
                .orElseGet(() -> Result.error("规则不存在"));
    }

    @PostMapping("/rules")
    public Result<JudgmentRule> createRule(@RequestBody JudgmentRule rule) {
        JudgmentRule saved = judgmentRuleService.saveRule(rule);
        return Result.success("创建成功", saved);
    }

    @PutMapping("/rules/{id}")
    public Result<JudgmentRule> updateRule(@PathVariable Long id, @RequestBody JudgmentRule rule) {
        Optional<JudgmentRule> existing = judgmentRuleService.getRuleById(id);
        if (existing.isEmpty()) {
            return Result.error("规则不存在");
        }
        rule.setId(id);
        JudgmentRule saved = judgmentRuleService.saveRule(rule);
        return Result.success("更新成功", saved);
    }

    @DeleteMapping("/rules/{id}")
    public Result<Void> deleteRule(@PathVariable Long id) {
        judgmentRuleService.deleteRule(id);
        return Result.success();
    }
}
