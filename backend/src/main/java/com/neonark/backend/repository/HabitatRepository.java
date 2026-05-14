package com.neonark.backend.repository;

import com.neonark.backend.entity.Habitat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HabitatRepository extends JpaRepository<Habitat, Integer> {

    Optional<Habitat> findByName(String name);
}