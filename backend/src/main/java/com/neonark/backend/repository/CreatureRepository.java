package com.neonark.backend.repository;

import com.neonark.backend.entity.Creature;
import com.neonark.backend.entity.CreatureStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreatureRepository extends JpaRepository<Creature, Integer> {

    List<Creature> findByStatus(CreatureStatus status);

    List<Creature> findByRemovedAtIsNull();

    List<Creature> findByNameContainingIgnoreCase(String name);
}