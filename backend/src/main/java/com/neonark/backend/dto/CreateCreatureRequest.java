package com.neonark.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/*
 * DTO used when creating a new creature.
 */

public class CreateCreatureRequest {

    @NotBlank(message = "Creature name is required")
    private String name;

    @NotBlank(message = "Status is required")
    private String status;

    @NotNull(message = "Habitat ID is required")
    private Integer habitatId;

    // Default constructor
    public CreateCreatureRequest() {
    }

    // Getter for creature name
    public String getName() {
        return name;
    }

    // Setter for creature name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for status
    public String getStatus() {
        return status;
    }

    // Setter for status
    public void setStatus(String status) {
        this.status = status;
    }

    // Getter for habitat ID
    public Integer getHabitatId() {
        return habitatId;
    }

    // Setter for habitat ID
    public void setHabitatId(Integer habitatId) {
        this.habitatId = habitatId;
    }
}