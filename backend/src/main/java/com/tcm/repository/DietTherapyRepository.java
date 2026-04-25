package com.tcm.repository;

import com.tcm.entity.DietTherapy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DietTherapyRepository extends JpaRepository<DietTherapy, Long> {

    List<DietTherapy> findByDeletedFalseOrderBySortOrderAsc();

    List<DietTherapy> findByConstitutionTypeIdAndDeletedFalseOrderBySortOrderAsc(Long constitutionTypeId);

    List<DietTherapy> findByConstitutionTypeIdAndIsRecommendedTrueAndDeletedFalseOrderBySortOrderAsc(Long constitutionTypeId);

    Optional<DietTherapy> findByIdAndDeletedFalse(Long id);
}
