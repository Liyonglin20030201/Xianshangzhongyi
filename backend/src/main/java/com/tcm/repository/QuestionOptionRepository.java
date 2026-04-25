package com.tcm.repository;

import com.tcm.entity.QuestionOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionOptionRepository extends JpaRepository<QuestionOption, Long> {

    List<QuestionOption> findByQuestionIdAndDeletedFalseOrderBySortOrderAsc(Long questionId);

    Optional<QuestionOption> findByIdAndDeletedFalse(Long id);
}
