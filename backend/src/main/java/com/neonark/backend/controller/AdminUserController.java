package com.neonark.backend.controller;

import com.neonark.backend.dto.UserResponse;
import com.neonark.backend.service.AdminUserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AdminUserController {

    private final AdminUserService
            adminUserService;

    public AdminUserController(
            AdminUserService adminUserService
    ) {
        this.adminUserService =
                adminUserService;
    }

    /*
     * GET /api/admin/users
     */
    @GetMapping("/api/admin/users")
    public List<UserResponse> getAllUsers() {

        return adminUserService
                .getAllUsers();
    }
}