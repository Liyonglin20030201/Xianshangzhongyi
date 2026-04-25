package com.tcm.service;

import com.tcm.entity.ConstitutionType;
import com.tcm.repository.ConstitutionTypeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConstitutionTypeService {

    private final ConstitutionTypeRepository constitutionTypeRepository;

    public List<ConstitutionType> getAllConstitutions() {
        return constitutionTypeRepository.findByDeletedFalseOrderBySortOrderAsc();
    }

    public Optional<ConstitutionType> getConstitutionById(Long id) {
        return constitutionTypeRepository.findByIdAndDeletedFalse(id);
    }

    public Optional<ConstitutionType> getConstitutionByCode(String code) {
        return constitutionTypeRepository.findByCodeAndDeletedFalse(code);
    }

    @Transactional
    public ConstitutionType saveConstitution(ConstitutionType constitution) {
        return constitutionTypeRepository.save(constitution);
    }

    @Transactional
    public void deleteConstitution(Long id) {
        Optional<ConstitutionType> constitutionOpt = constitutionTypeRepository.findByIdAndDeletedFalse(id);
        constitutionOpt.ifPresent(constitution -> {
            constitution.setDeleted(true);
            constitutionTypeRepository.save(constitution);
        });
    }

    public Optional<ConstitutionType> getDefaultConstitution() {
        return constitutionTypeRepository.findByIsDefaultTrueAndDeletedFalse();
    }
}
