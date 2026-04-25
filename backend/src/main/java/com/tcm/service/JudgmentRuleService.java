package com.tcm.service;

import com.tcm.entity.JudgmentRule;
import com.tcm.repository.JudgmentRuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class JudgmentRuleService {

    private final JudgmentRuleRepository judgmentRuleRepository;

    public List<JudgmentRule> getAllRules() {
        return judgmentRuleRepository.findByDeletedFalseOrderByPriorityDesc();
    }

    public List<JudgmentRule> getRulesByConstitutionId(Long constitutionId) {
        return judgmentRuleRepository.findByConstitutionTypeIdAndDeletedFalseOrderByPriorityDesc(constitutionId);
    }

    public List<JudgmentRule> getActiveRules() {
        return judgmentRuleRepository.findByIsActiveTrueAndDeletedFalseOrderByPriorityDesc();
    }

    public Optional<JudgmentRule> getRuleById(Long id) {
        return judgmentRuleRepository.findByIdAndDeletedFalse(id);
    }

    @Transactional
    public JudgmentRule saveRule(JudgmentRule rule) {
        return judgmentRuleRepository.save(rule);
    }

    @Transactional
    public void deleteRule(Long id) {
        Optional<JudgmentRule> ruleOpt = judgmentRuleRepository.findByIdAndDeletedFalse(id);
        ruleOpt.ifPresent(rule -> {
            rule.setDeleted(true);
            judgmentRuleRepository.save(rule);
        });
    }
}
