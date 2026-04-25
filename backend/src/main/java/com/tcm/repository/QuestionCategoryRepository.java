package com.tcm.repository;

import com.tcm.entity.QuestionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionCategoryRepository extends JpaRepository<QuestionCategory, Long> {

    List<QuestionCategory> findByDeletedFalseOrderBySortOrderAsc();

    Optional<QuestionCategory> findByCodeAndDeletedFalse(String code);

    Optional<QuestionCategory> findByIdAndDeletedFalse(Long id);
}
