package com.neonark.backend.service;

import com.neonark.backend.dto.UserResponse;
import com.neonark.backend.entity.AppUser;
import com.neonark.backend.repository.AppUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminUserService {

    private final AppUserRepository appUserRepository;

    public AdminUserService(
            AppUserRepository appUserRepository
    ) {
        this.appUserRepository = appUserRepository;
    }

    /*
     * Return all users.
     */
    public List<UserResponse> getAllUsers() {

        List<AppUser> users =
                appUserRepository.findAll();

        return users.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /*
     * Convert entity to DTO.
     */
    private UserResponse mapToResponse(
            AppUser user
    ) {

        UserResponse response =
                new UserResponse();

        response.setId(user.getId());
        response.setFullName(
                user.getFullName()
        );
        response.setEmail(
                user.getEmail()
        );
        response.setActive(
                user.getActive()
        );

        return response;
    }
}