package com.tcm.repository;

import com.tcm.entity.Question;
import com.tcm.entity.QuestionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByDeletedFalseOrderBySortOrderAsc();

    List<Question> findByCategoryAndDeletedFalseOrderBySortOrderAsc(QuestionCategory category);

    List<Question> findByCategoryIdAndDeletedFalseOrderBySortOrderAsc(Long categoryId);

    Optional<Question> findByIdAndDeletedFalse(Long id);

    @Query("SELECT q FROM Question q LEFT JOIN FETCH q.options WHERE q.deleted = false AND q.isActive = true ORDER BY q.sortOrder ASC")
    List<Question> findAllWithOptions();

    @Query("SELECT q FROM Question q LEFT JOIN FETCH q.options WHERE q.category.id = :categoryId AND q.deleted = false AND q.isActive = true ORDER BY q.sortOrder ASC")
    List<Question> findByCategoryIdWithOptions(Long categoryId);
}
