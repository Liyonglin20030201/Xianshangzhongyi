package com.tcm.controller;

import com.tcm.common.Result;
import com.tcm.entity.Admin;
import com.tcm.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admins")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping
    public Result<List<Admin>> getAllAdmins() {
        List<Admin> admins = adminService.getAllAdmins();
        return Result.success(admins);
    }

    @GetMapping("/{id}")
    public Result<Admin> getAdminById(@PathVariable Long id) {
        Optional<Admin> admin = adminService.getAdminById(id);
        return admin.map(Result::success)
                .orElseGet(() -> Result.error("管理员不存在"));
    }

    @PostMapping
    public Result<Admin> createAdmin(@RequestBody Admin admin) {
        try {
            Admin saved = adminService.createAdmin(admin);
            return Result.success("创建成功", saved);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Result<Admin> updateAdmin(@PathVariable Long id, @RequestBody Admin admin) {
        try {
            Admin updated = adminService.updateAdmin(id, admin);
            return Result.success("更新成功", updated);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteAdmin(@PathVariable Long id) {
        adminService.deleteAdmin(id);
        return Result.success();
    }
}
