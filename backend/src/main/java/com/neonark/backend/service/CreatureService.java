package com.neonark.backend.service;
import com.neonark.backend.exception.ResourceNotFoundException;
import com.neonark.backend.exception.ConflictException;

import com.neonark.backend.dto.CreatureResponse;
import com.neonark.backend.dto.CreateCreatureRequest;
import com.neonark.backend.dto.HabitatResponse;
import com.neonark.backend.dto.RenameCreatureRequest;
import com.neonark.backend.entity.Creature;
import com.neonark.backend.entity.CreatureStatus;
import com.neonark.backend.entity.Habitat;
import com.neonark.backend.repository.CreatureRepository;
import com.neonark.backend.repository.HabitatRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

/*
 * Service layer for creature business logic.
 */
@Service
public class CreatureService {

    private final CreatureRepository creatureRepository;
    private final HabitatRepository habitatRepository;

    /*
     * Constructor injection.
     */
    public CreatureService(
            CreatureRepository creatureRepository,
            HabitatRepository habitatRepository
    ) {
        this.creatureRepository = creatureRepository;
        this.habitatRepository = habitatRepository;
    }

    /*
     * Return creatures.
     * Active creatures appear by default.
     * Removed creatures can be included when requested.
     */
    public List<CreatureResponse> getAllCreatures(
            boolean includeRemoved
    ) {
        List<Creature> creatures;

        if (includeRemoved) {
            creatures = creatureRepository.findAll();
        } else {
            creatures = creatureRepository.findByRemovedAtIsNull();
        }

        return creatures.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /*
     * Return one creature by ID.
     */
    public CreatureResponse getCreatureById(Integer id) {
        Creature creature = creatureRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Creature not found"));

        return mapToResponse(creature);
    }

    /*
     * Create a new creature.
     */
    public CreatureResponse createCreature(
            CreateCreatureRequest request
    ) {
        Habitat habitat = habitatRepository.findById(
                request.getHabitatId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Habitat not found"));

        Creature creature = new Creature();

        creature.setName(request.getName());

        creature.setStatus(
                CreatureStatus.valueOf(
                        request.getStatus().toUpperCase()
                )
        );

        creature.setHabitat(habitat);

        Creature savedCreature = creatureRepository.save(creature);

        return mapToResponse(savedCreature);
    }

    /*
     * Rename creature.
     */
    public CreatureResponse renameCreature(
            Integer id,
            RenameCreatureRequest request
    ) {
        Creature creature = creatureRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Creature not found"));

        creature.setName(request.getName());

        Creature updatedCreature = creatureRepository.save(creature);

        return mapToResponse(updatedCreature);
    }

    /*
     * Soft delete creature.
     */
    public void removeCreature(Integer id) {
        Creature creature = creatureRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Creature not found"));

        creature.setRemovedAt(java.time.Instant.now());
        creature.setStatus(CreatureStatus.REMOVED);

        creatureRepository.save(creature);
    }

    /*
     * Convert entity to DTO response.
     */
    private CreatureResponse mapToResponse(
            Creature creature
    ) {
        HabitatResponse habitatResponse = new HabitatResponse();

        habitatResponse.setId(
                creature.getHabitat().getId()
        );

        habitatResponse.setName(
                creature.getHabitat().getName()
        );

        habitatResponse.setZone(
                creature.getHabitat().getZone()
        );

        habitatResponse.setCapacity(
                creature.getHabitat().getCapacity()
        );

        CreatureResponse response = new CreatureResponse();

        response.setId(creature.getId());
        response.setName(creature.getName());
        response.setStatus(creature.getStatus().name());
        response.setHabitat(habitatResponse);

        return response;
    }
}