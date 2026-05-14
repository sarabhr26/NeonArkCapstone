package com.neonark.backend.controller;

import com.neonark.backend.dto.CreatureResponse;
import com.neonark.backend.dto.CreateCreatureRequest;
import com.neonark.backend.dto.RenameCreatureRequest;
import com.neonark.backend.service.CreatureService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * Controller layer for creature API routes.
 * This class receives HTTP requests from the client.
 */
@RestController
@RequestMapping("/api/creatures")
public class CreatureController {

    private final CreatureService creatureService;

    /*
     * Constructor injection.
     */
    public CreatureController(CreatureService creatureService) {
        this.creatureService = creatureService;
    }

    /*
     * GET /api/creatures
     * Returns active creatures by default.
     * Include removed creatures when requested.
     */
    @GetMapping
    public List<CreatureResponse> getAllCreatures(
            @RequestParam(defaultValue = "false")
            boolean includeRemoved
    ) {

        return creatureService.getAllCreatures(
                includeRemoved
        );
    }

    /*
     * GET /api/creatures/{id}
     * Returns one creature by ID.
     */
    @GetMapping("/{id}")
    public CreatureResponse getCreatureById(
            @PathVariable Integer id
    ) {

        return creatureService.getCreatureById(id);
    }

    /*
     * POST /api/creatures
     * Creates a new creature.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatureResponse createCreature(
            @Valid @RequestBody
            CreateCreatureRequest request
    ) {

        return creatureService.createCreature(request);
    }

    /*
     * PUT /api/creatures/{id}/name
     * Renames one creature.
     */
    @PutMapping("/{id}/name")
    public CreatureResponse renameCreature(
            @PathVariable Integer id,
            @Valid @RequestBody
            RenameCreatureRequest request
    ) {

        return creatureService.renameCreature(
                id,
                request
        );
    }

    /*
     * DELETE /api/creatures/{id}
     * Soft deletes one creature.
     */
    @DeleteMapping("/{id}")
    public String removeCreature(
            @PathVariable Integer id
    ) {

        creatureService.removeCreature(id);

        return "Creature removed successfully";
    }
}