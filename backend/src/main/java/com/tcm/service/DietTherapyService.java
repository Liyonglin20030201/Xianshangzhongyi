package com.tcm.service;

import com.tcm.entity.DietTherapy;
import com.tcm.repository.DietTherapyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class DietTherapyService {

    private final DietTherapyRepository dietTherapyRepository;

    public List<DietTherapy> getAllDietTherapies() {
        return dietTherapyRepository.findByDeletedFalseOrderBySortOrderAsc();
    }

    public List<DietTherapy> getDietTherapiesByConstitutionId(Long constitutionId) {
        return dietTherapyRepository.findByConstitutionTypeIdAndDeletedFalseOrderBySortOrderAsc(constitutionId);
    }

    public List<DietTherapy> getRecommendedDietTherapiesByConstitutionId(Long constitutionId) {
        return dietTherapyRepository.findByConstitutionTypeIdAndIsRecommendedTrueAndDeletedFalseOrderBySortOrderAsc(constitutionId);
    }

    public Optional<DietTherapy> getDietTherapyById(Long id) {
        return dietTherapyRepository.findByIdAndDeletedFalse(id);
    }

    @Transactional
    public DietTherapy saveDietTherapy(DietTherapy dietTherapy) {
        return dietTherapyRepository.save(dietTherapy);
    }

    @Transactional
    public void deleteDietTherapy(Long id) {
        Optional<DietTherapy> therapyOpt = dietTherapyRepository.findByIdAndDeletedFalse(id);
        therapyOpt.ifPresent(therapy -> {
            therapy.setDeleted(true);
            dietTherapyRepository.save(therapy);
        });
    }
}
