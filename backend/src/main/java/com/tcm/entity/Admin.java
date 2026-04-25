package com.tcm.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "admin")
public class Admin extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(name = "real_name")
    private String realName;

    private String email;

    private String phone;

    private String role = "ADMIN";

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "last_login_time")
    private LocalDateTime lastLoginTime;
}
