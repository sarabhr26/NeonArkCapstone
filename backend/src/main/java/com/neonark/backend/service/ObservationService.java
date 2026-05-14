package com.neonark.backend.service;

import com.neonark.backend.dto.ObservationResponse;
import com.neonark.backend.entity.Observation;
import com.neonark.backend.repository.ObservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/*
 * Service layer for observation logic.
 */
@Service
public class ObservationService {

    private final ObservationRepository observationRepository;

    /*
     * Constructor injection.
     */
    public ObservationService(
            ObservationRepository observationRepository
    ) {
        this.observationRepository = observationRepository;
    }

    /*
     * Return observations for one creature.
     */
    public List<ObservationResponse> getObservationsForCreature(
            Integer creatureId
    ) {

        List<Observation> observations =
                observationRepository
                        .findByCreatureId(creatureId);

        return observations.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /*
     * Convert entity to DTO.
     */
    private ObservationResponse mapToResponse(
            Observation observation
    ) {

        ObservationResponse response =
                new ObservationResponse();

        response.setId(observation.getId());

        response.setNote(observation.getNote());

        response.setObservedAt(
                observation.getObservedAt()
        );

        return response;
    }
}