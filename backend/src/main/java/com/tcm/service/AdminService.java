package com.tcm.service;

import com.tcm.entity.Admin;
import com.tcm.repository.AdminRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private Long jwtExpiration;

    public Map<String, Object> login(String username, String password) {
        Optional<Admin> adminOpt = adminRepository.findByUsernameAndDeletedFalse(username);

        if (adminOpt.isEmpty()) {
            throw new RuntimeException("用户名或密码错误");
        }

        Admin admin = adminOpt.get();

        if (!admin.getIsActive()) {
            throw new RuntimeException("账号已被禁用");
        }

        if (!passwordEncoder.matches(password, admin.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        admin.setLastLoginTime(LocalDateTime.now());
        adminRepository.save(admin);

        String token = generateToken(admin);

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("admin", buildAdminInfo(admin));

        return result;
    }

    private String generateToken(Admin admin) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpiration);

        return Jwts.builder()
                .setSubject(String.valueOf(admin.getId()))
                .claim("username", admin.getUsername())
                .claim("role", admin.getRole())
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SignatureAlgorithm.HS512, jwtSecret)
                .compact();
    }

    public Claims validateToken(String token) {
        try {
            return Jwts.parser()
                    .setSigningKey(jwtSecret)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            log.error("Token验证失败: {}", e.getMessage());
            return null;
        }
    }

    private Map<String, Object> buildAdminInfo(Admin admin) {
        Map<String, Object> info = new HashMap<>();
        info.put("id", admin.getId());
        info.put("username", admin.getUsername());
        info.put("realName", admin.getRealName());
        info.put("email", admin.getEmail());
        info.put("phone", admin.getPhone());
        info.put("role", admin.getRole());
        return info;
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Optional<Admin> getAdminById(Long id) {
        return adminRepository.findByIdAndDeletedFalse(id);
    }

    @Transactional
    public Admin createAdmin(Admin admin) {
        if (adminRepository.findByUsernameAndDeletedFalse(admin.getUsername()).isPresent()) {
            throw new RuntimeException("用户名已存在");
        }
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        return adminRepository.save(admin);
    }

    @Transactional
    public Admin updateAdmin(Long id, Admin adminDetails) {
        Optional<Admin> adminOpt = adminRepository.findByIdAndDeletedFalse(id);
        if (adminOpt.isEmpty()) {
            throw new RuntimeException("管理员不存在");
        }

        Admin admin = adminOpt.get();
        if (adminDetails.getRealName() != null) {
            admin.setRealName(adminDetails.getRealName());
        }
        if (adminDetails.getEmail() != null) {
            admin.setEmail(adminDetails.getEmail());
        }
        if (adminDetails.getPhone() != null) {
            admin.setPhone(adminDetails.getPhone());
        }
        if (adminDetails.getRole() != null) {
            admin.setRole(adminDetails.getRole());
        }
        if (adminDetails.getIsActive() != null) {
            admin.setIsActive(adminDetails.getIsActive());
        }
        if (adminDetails.getPassword() != null && !adminDetails.getPassword().isEmpty()) {
            admin.setPassword(passwordEncoder.encode(adminDetails.getPassword()));
        }

        return adminRepository.save(admin);
    }

    @Transactional
    public void deleteAdmin(Long id) {
        Optional<Admin> adminOpt = adminRepository.findByIdAndDeletedFalse(id);
        adminOpt.ifPresent(admin -> {
            admin.setDeleted(true);
            adminRepository.save(admin);
        });
    }
}
