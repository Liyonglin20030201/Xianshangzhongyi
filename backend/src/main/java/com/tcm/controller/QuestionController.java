package com.tcm.controller;

import com.tcm.common.Result;
import com.tcm.entity.Question;
import com.tcm.entity.QuestionCategory;
import com.tcm.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @GetMapping("/categories")
    public Result<List<QuestionCategory>> getCategories() {
        List<QuestionCategory> categories = questionService.getAllCategories();
        return Result.success(categories);
    }

    @GetMapping("/categories/{id}")
    public Result<QuestionCategory> getCategoryById(@PathVariable Long id) {
        Optional<QuestionCategory> category = questionService.getCategoryById(id);
        return category.map(Result::success)
                .orElseGet(() -> Result.error("分类不存在"));
    }

    @GetMapping
    public Result<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return Result.success(questions);
    }

    @GetMapping("/grouped")
    public Result<List<Map<String, Object>>> getQuestionsGroupedByCategory() {
        Map<QuestionCategory, List<Question>> grouped = questionService.getQuestionsGroupedByCategory();
        
        List<Map<String, Object>> result = grouped.entrySet().stream()
                .sorted((e1, e2) -> e1.getKey().getSortOrder().compareTo(e2.getKey().getSortOrder()))
                .map(entry -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("category", entry.getKey());
                    item.put("questions", entry.getValue());
                    return item;
                })
                .toList();
        
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<Question> getQuestionById(@PathVariable Long id) {
        Optional<Question> question = questionService.getQuestionById(id);
        return question.map(Result::success)
                .orElseGet(() -> Result.error("问题不存在"));
    }

    @PostMapping
    public Result<Question> createQuestion(@RequestBody Question question) {
        Question saved = questionService.saveQuestion(question);
        return Result.success("创建成功", saved);
    }

    @PutMapping("/{id}")
    public Result<Question> updateQuestion(@PathVariable Long id, @RequestBody Question question) {
        Optional<Question> existing = questionService.getQuestionById(id);
        if (existing.isEmpty()) {
            return Result.error("问题不存在");
        }
        question.setId(id);
        Question saved = questionService.saveQuestion(question);
        return Result.success("更新成功", saved);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return Result.success();
    }

    @PostMapping("/categories")
    public Result<QuestionCategory> createCategory(@RequestBody QuestionCategory category) {
        QuestionCategory saved = questionService.saveCategory(category);
        return Result.success("创建成功", saved);
    }

    @PutMapping("/categories/{id}")
    public Result<QuestionCategory> updateCategory(@PathVariable Long id, @RequestBody QuestionCategory category) {
        Optional<QuestionCategory> existing = questionService.getCategoryById(id);
        if (existing.isEmpty()) {
            return Result.error("分类不存在");
        }
        category.setId(id);
        QuestionCategory saved = questionService.saveCategory(category);
        return Result.success("更新成功", saved);
    }

    @DeleteMapping("/categories/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        questionService.deleteCategory(id);
        return Result.success();
    }
}
