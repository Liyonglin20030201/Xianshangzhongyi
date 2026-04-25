package com.tcm.controller;

import com.tcm.common.Result;
import com.tcm.dto.LoginDTO;
import com.tcm.service.AdminService;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AdminService adminService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Valid @RequestBody LoginDTO loginDTO) {
        try {
            Map<String, Object> result = adminService.login(loginDTO.getUsername(), loginDTO.getPassword());
            return Result.success("登录成功", result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/validate")
    public Result<Map<String, Object>> validateToken(@RequestHeader(value = "Authorization", required = false) String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            return Result.error(401, "Token无效");
        }

        String token = authorization.substring(7);
        Claims claims = adminService.validateToken(token);

        if (claims == null) {
            return Result.error(401, "Token已过期或无效");
        }

        return Result.success(Map.of(
                "valid", true,
                "adminId", claims.getSubject(),
                "username", claims.get("username"),
                "role", claims.get("role")
        ));
    }
}
