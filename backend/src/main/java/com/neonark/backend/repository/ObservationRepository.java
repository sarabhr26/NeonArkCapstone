package com.neonark.backend.repository;

import com.neonark.backend.entity.Observation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * Repository for observation database operations.
 */
@Repository
public interface ObservationRepository
        extends JpaRepository<Observation, Integer> {

    /*
     * Find observations for one creature.
     */
    List<Observation> findByCreatureId(Integer creatureId);
}