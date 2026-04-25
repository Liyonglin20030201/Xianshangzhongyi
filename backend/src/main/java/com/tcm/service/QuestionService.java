package com.tcm.service;

import com.tcm.entity.Question;
import com.tcm.entity.QuestionCategory;
import com.tcm.repository.QuestionCategoryRepository;
import com.tcm.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionCategoryRepository categoryRepository;

    public List<QuestionCategory> getAllCategories() {
        return categoryRepository.findByDeletedFalseOrderBySortOrderAsc();
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAllWithOptions();
    }

    public Map<QuestionCategory, List<Question>> getQuestionsGroupedByCategory() {
        List<QuestionCategory> categories = getAllCategories();
        Map<QuestionCategory, List<Question>> result = new HashMap<>();

        for (QuestionCategory category : categories) {
            List<Question> questions = questionRepository.findByCategoryIdWithOptions(category.getId());
            result.put(category, questions);
        }

        return result;
    }

    public Optional<Question> getQuestionById(Long id) {
        return questionRepository.findByIdAndDeletedFalse(id);
    }

    @Transactional
    public Question saveQuestion(Question question) {
        return questionRepository.save(question);
    }

    @Transactional
    public void deleteQuestion(Long id) {
        Optional<Question> questionOpt = questionRepository.findByIdAndDeletedFalse(id);
        questionOpt.ifPresent(question -> {
            question.setDeleted(true);
            questionRepository.save(question);
        });
    }

    @Transactional
    public QuestionCategory saveCategory(QuestionCategory category) {
        return categoryRepository.save(category);
    }

    @Transactional
    public void deleteCategory(Long id) {
        Optional<QuestionCategory> categoryOpt = categoryRepository.findByIdAndDeletedFalse(id);
        categoryOpt.ifPresent(category -> {
            category.setDeleted(true);
            categoryRepository.save(category);
        });
    }

    public Optional<QuestionCategory> getCategoryById(Long id) {
        return categoryRepository.findByIdAndDeletedFalse(id);
    }
}
