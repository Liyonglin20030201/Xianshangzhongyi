package com.tcm.controller;

import com.tcm.common.Result;
import com.tcm.entity.DietTherapy;
import com.tcm.service.DietTherapyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/diet-therapies")
@RequiredArgsConstructor
public class DietTherapyController {

    private final DietTherapyService dietTherapyService;

    @GetMapping
    public Result<List<DietTherapy>> getAllDietTherapies() {
        List<DietTherapy> therapies = dietTherapyService.getAllDietTherapies();
        return Result.success(therapies);
    }

    @GetMapping("/{id}")
    public Result<DietTherapy> getDietTherapyById(@PathVariable Long id) {
        Optional<DietTherapy> therapy = dietTherapyService.getDietTherapyById(id);
        return therapy.map(Result::success)
                .orElseGet(() -> Result.error("食疗方不存在"));
    }

    @GetMapping("/constitution/{constitutionId}")
    public Result<List<DietTherapy>> getDietTherapiesByConstitution(@PathVariable Long constitutionId) {
        List<DietTherapy> therapies = dietTherapyService.getDietTherapiesByConstitutionId(constitutionId);
        return Result.success(therapies);
    }

    @GetMapping("/constitution/{constitutionId}/recommended")
    public Result<List<DietTherapy>> getRecommendedDietTherapies(@PathVariable Long constitutionId) {
        List<DietTherapy> therapies = dietTherapyService.getRecommendedDietTherapiesByConstitutionId(constitutionId);
        return Result.success(therapies);
    }

    @PostMapping
    public Result<DietTherapy> createDietTherapy(@RequestBody DietTherapy therapy) {
        DietTherapy saved = dietTherapyService.saveDietTherapy(therapy);
        return Result.success("创建成功", saved);
    }

    @PutMapping("/{id}")
    public Result<DietTherapy> updateDietTherapy(@PathVariable Long id, @RequestBody DietTherapy therapy) {
        Optional<DietTherapy> existing = dietTherapyService.getDietTherapyById(id);
        if (existing.isEmpty()) {
            return Result.error("食疗方不存在");
        }
        therapy.setId(id);
        DietTherapy saved = dietTherapyService.saveDietTherapy(therapy);
        return Result.success("更新成功", saved);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteDietTherapy(@PathVariable Long id) {
        dietTherapyService.deleteDietTherapy(id);
        return Result.success();
    }
}
