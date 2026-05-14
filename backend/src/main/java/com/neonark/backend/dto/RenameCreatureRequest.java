package com.neonark.backend.dto;

import jakarta.validation.constraints.NotBlank;

/*
 * DTO used when renaming a creature.
 */

public class RenameCreatureRequest {

    @NotBlank(message = "New name is required")
    private String name;

    // Default constructor
    public RenameCreatureRequest() {
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }
}