package com.neonark.backend.controller;

import com.neonark.backend.dto.ObservationResponse;
import com.neonark.backend.service.ObservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * Controller for observation routes.
 */
@RestController
@RequestMapping("/api/creatures")
public class ObservationController {

    private final ObservationService observationService;

    /*
     * Constructor injection.
     */
    public ObservationController(
            ObservationService observationService
    ) {
        this.observationService = observationService;
    }

    /*
     * GET /api/creatures/{id}/observations
     * Returns observations for one creature.
     */
    @GetMapping("/{id}/observations")
    public List<ObservationResponse>
    getObservationsForCreature(
            @PathVariable Integer id
    ) {

        return observationService
                .getObservationsForCreature(id);
    }
}