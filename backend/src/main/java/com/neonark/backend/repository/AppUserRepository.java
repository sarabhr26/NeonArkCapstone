package com.neonark.backend.repository;

import com.neonark.backend.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository
        extends JpaRepository<AppUser, Integer> {
}
