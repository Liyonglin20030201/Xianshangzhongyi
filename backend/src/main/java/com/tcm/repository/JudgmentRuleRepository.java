package com.tcm.repository;

import com.tcm.entity.JudgmentRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JudgmentRuleRepository extends JpaRepository<JudgmentRule, Long> {

    List<JudgmentRule> findByDeletedFalseOrderByPriorityDesc();

    List<JudgmentRule> findByConstitutionTypeIdAndDeletedFalseOrderByPriorityDesc(Long constitutionTypeId);

    List<JudgmentRule> findByIsActiveTrueAndDeletedFalseOrderByPriorityDesc();

    Optional<JudgmentRule> findByIdAndDeletedFalse(Long id);
}
