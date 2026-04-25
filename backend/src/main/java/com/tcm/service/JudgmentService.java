package com.tcm.service;

import com.tcm.dto.AnswerDTO;
import com.tcm.dto.ConstitutionResultDTO;
import com.tcm.entity.*;
import com.tcm.repository.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class JudgmentService {

    private final ConstitutionTypeRepository constitutionTypeRepository;
    private final JudgmentRuleRepository judgmentRuleRepository;
    private final DietTherapyRepository dietTherapyRepository;
    private final UserRecordRepository userRecordRepository;
    private final QuestionOptionRepository questionOptionRepository;
    private final ObjectMapper objectMapper;

    private static final int MIN_PING_HE_SCORE = 30;
    private static final int SECONDARY_THRESHOLD = 15;

    @Transactional
    public ConstitutionResultDTO judgeConstitution(String userName, Integer age, String gender,
                                                    List<AnswerDTO> answers) {
        log.info("开始体质判定，用户: {}, 答案数量: {}", userName, answers.size());

        Map<Long, ConstitutionScore> constitutionScores = calculateConstitutionScores(answers);

        ConstitutionType primaryConstitution = determinePrimaryConstitution(constitutionScores);

        List<ConstitutionType> secondaryConstitutions = determineSecondaryConstitutions(
                constitutionScores, primaryConstitution);

        List<DietTherapy> dietTherapies = getRecommendedDietTherapies(primaryConstitution, secondaryConstitutions);

        int totalScore = constitutionScores.values().stream()
                .mapToInt(ConstitutionScore::getTotalScore)
                .sum();

        String reportContent = generateReportContent(primaryConstitution, secondaryConstitutions, dietTherapies);

        UserRecord userRecord = saveUserRecord(userName, age, gender, totalScore,
                primaryConstitution, secondaryConstitutions, answers, reportContent);

        ConstitutionResultDTO result = new ConstitutionResultDTO();
        result.setRecordId(userRecord.getId());
        result.setTotalScore(totalScore);
        result.setPrimaryConstitution(primaryConstitution);
        result.setSecondaryConstitutions(secondaryConstitutions);
        result.setDietTherapies(dietTherapies);
        result.setReportContent(reportContent);

        log.info("体质判定完成，主要体质: {}, 兼夹体质数量: {}",
                primaryConstitution.getName(), secondaryConstitutions.size());

        return result;
    }

    private Map<Long, ConstitutionScore> calculateConstitutionScores(List<AnswerDTO> answers) {
        Map<Long, ConstitutionScore> scores = new HashMap<>();

        List<ConstitutionType> allConstitutions = constitutionTypeRepository.findByDeletedFalseOrderBySortOrderAsc();
        for (ConstitutionType constitution : allConstitutions) {
            scores.put(constitution.getId(), new ConstitutionScore(constitution.getId(), 0, 0));
        }

        for (AnswerDTO answer : answers) {
            int score = 0;

            if (answer.getOptionId() != null) {
                Optional<QuestionOption> optionOpt = questionOptionRepository.findByIdAndDeletedFalse(answer.getOptionId());
                if (optionOpt.isPresent()) {
                    score = optionOpt.get().getOptionValue();
                }
            } else if (answer.getOptionIds() != null && !answer.getOptionIds().isEmpty()) {
                for (Long optionId : answer.getOptionIds()) {
                    Optional<QuestionOption> optionOpt = questionOptionRepository.findByIdAndDeletedFalse(optionId);
                    if (optionOpt.isPresent()) {
                        score += optionOpt.get().getOptionValue();
                    }
                }
            } else if (answer.getScore() != null) {
                score = answer.getScore();
            }

            distributeScoreToConstitutions(scores, score, answer.getQuestionId());
        }

        return scores;
    }

    private void distributeScoreToConstitutions(Map<Long, ConstitutionScore> scores,
                                                  int score, Long questionId) {
        List<JudgmentRule> activeRules = judgmentRuleRepository.findByIsActiveTrueAndDeletedFalseOrderByPriorityDesc();

        for (JudgmentRule rule : activeRules) {
            if (matchesRule(rule, questionId, score)) {
                ConstitutionScore constitutionScore = scores.get(rule.getConstitutionType().getId());
                if (constitutionScore != null) {
                    constitutionScore.addScore(score);
                    constitutionScore.incrementMatchCount();
                }
            }
        }

        if (activeRules.isEmpty()) {
            ConstitutionType pingHe = constitutionTypeRepository.findByIsDefaultTrueAndDeletedFalse()
                    .orElse(null);
            if (pingHe != null) {
                ConstitutionScore scoreObj = scores.get(pingHe.getId());
                if (scoreObj != null) {
                    scoreObj.addScore(score);
                    scoreObj.incrementMatchCount();
                }
            }
        }
    }

    private boolean matchesRule(JudgmentRule rule, Long questionId, int score) {
        if ("SCORE".equals(rule.getRuleType())) {
            return score >= rule.getMinScore() && score <= rule.getMaxScore();
        }
        return false;
    }

    private ConstitutionType determinePrimaryConstitution(Map<Long, ConstitutionScore> scores) {
        List<Map.Entry<Long, ConstitutionScore>> sortedScores = scores.entrySet().stream()
                .sorted((a, b) -> {
                    int scoreCompare = Integer.compare(b.getValue().getTotalScore(), a.getValue().getTotalScore());
                    if (scoreCompare != 0) {
                        return scoreCompare;
                    }
                    return Integer.compare(b.getValue().getMatchCount(), a.getValue().getMatchCount());
                })
                .collect(Collectors.toList());

        ConstitutionScore topScore = sortedScores.get(0).getValue();
        ConstitutionType pingHe = constitutionTypeRepository.findByIsDefaultTrueAndDeletedFalse().orElse(null);

        if (pingHe != null && topScore.getConstitutionId().equals(pingHe.getId())) {
            return pingHe;
        }

        if (topScore.getTotalScore() < MIN_PING_HE_SCORE && pingHe != null) {
            return pingHe;
        }

        return constitutionTypeRepository.findByIdAndDeletedFalse(topScore.getConstitutionId())
                .orElse(pingHe);
    }

    private List<ConstitutionType> determineSecondaryConstitutions(
            Map<Long, ConstitutionScore> scores, ConstitutionType primary) {
        List<ConstitutionType> secondaries = new ArrayList<>();

        for (Map.Entry<Long, ConstitutionScore> entry : scores.entrySet()) {
            if (entry.getKey().equals(primary.getId())) {
                continue;
            }

            ConstitutionScore score = entry.getValue();
            if (score.getTotalScore() >= SECONDARY_THRESHOLD) {
                constitutionTypeRepository.findByIdAndDeletedFalse(entry.getKey())
                        .ifPresent(secondaries::add);
            }
        }

        return secondaries;
    }

    private List<DietTherapy> getRecommendedDietTherapies(
            ConstitutionType primary, List<ConstitutionType> secondaries) {
        List<DietTherapy> therapies = new ArrayList<>();

        List<DietTherapy> primaryTherapies = dietTherapyRepository
                .findByConstitutionTypeIdAndIsRecommendedTrueAndDeletedFalseOrderBySortOrderAsc(primary.getId());
        therapies.addAll(primaryTherapies);

        for (ConstitutionType secondary : secondaries) {
            List<DietTherapy> secondaryTherapies = dietTherapyRepository
                    .findByConstitutionTypeIdAndIsRecommendedTrueAndDeletedFalseOrderBySortOrderAsc(secondary.getId());
            therapies.addAll(secondaryTherapies);
        }

        if (therapies.isEmpty()) {
            therapies.addAll(dietTherapyRepository
                    .findByConstitutionTypeIdAndDeletedFalseOrderBySortOrderAsc(primary.getId()));
        }

        return therapies;
    }

    private String generateReportContent(ConstitutionType primary,
                                          List<ConstitutionType> secondaries,
                                          List<DietTherapy> therapies) {
        StringBuilder report = new StringBuilder();

        report.append("【体质判定结果】\n\n");
        report.append("主要体质：").append(primary.getName()).append("\n\n");
        report.append("体质描述：").append(primary.getDescription()).append("\n\n");
        report.append("体质特征：").append(primary.getCharacteristics()).append("\n\n");
        report.append("发病倾向：").append(primary.getTendency()).append("\n\n");
        report.append("适应能力：").append(primary.getAdaptability()).append("\n\n");

        if (!secondaries.isEmpty()) {
            report.append("\n【兼夹体质】\n\n");
            for (ConstitutionType secondary : secondaries) {
                report.append("- ").append(secondary.getName()).append("\n");
                report.append("  描述：").append(secondary.getDescription()).append("\n\n");
            }
        }

        if (!therapies.isEmpty()) {
            report.append("\n【食疗推荐】\n\n");
            for (DietTherapy therapy : therapies) {
                report.append("■ ").append(therapy.getName()).append("\n\n");
                report.append("  食材：").append(therapy.getIngredients()).append("\n\n");
                report.append("  做法：").append(therapy.getMethod()).append("\n\n");
                report.append("  功效：").append(therapy.getEffect()).append("\n\n");
                if (therapy.getSuitableCrowd() != null) {
                    report.append("  适宜人群：").append(therapy.getSuitableCrowd()).append("\n\n");
                }
                if (therapy.getTaboo() != null) {
                    report.append("  禁忌：").append(therapy.getTaboo()).append("\n\n");
                }
            }
        }

        return report.toString();
    }

    private UserRecord saveUserRecord(String userName, Integer age, String gender,
                                        int totalScore, ConstitutionType primary,
                                        List<ConstitutionType> secondaries,
                                        List<AnswerDTO> answers, String reportContent) {
        UserRecord record = new UserRecord();
        record.setUserName(userName);
        record.setAge(age);
        record.setGender(gender);
        record.setTotalScore(totalScore);
        record.setPrimaryConstitution(primary);

        if (!secondaries.isEmpty()) {
            String secondaryIds = secondaries.stream()
                    .map(ConstitutionType::getId)
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
            record.setSecondaryConstitutionIds(secondaryIds);
        }

        try {
            record.setAnswers(objectMapper.writeValueAsString(answers));
        } catch (Exception e) {
            log.error("序列化答案失败", e);
        }

        record.setReportContent(reportContent);

        return userRecordRepository.save(record);
    }

    @lombok.Data
    @lombok.AllArgsConstructor
    private static class ConstitutionScore {
        private Long constitutionId;
        private int totalScore;
        private int matchCount;

        public void addScore(int score) {
            this.totalScore += score;
        }

        public void incrementMatchCount() {
            this.matchCount++;
        }
    }
}
