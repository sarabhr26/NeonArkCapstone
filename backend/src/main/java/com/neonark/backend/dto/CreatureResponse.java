package com.neonark.backend.dto;

/*
 * DTO returned to the client when creature data is requested.
 */

public class CreatureResponse {

    private Integer id;
    private String name;
    private String status;
    private HabitatResponse habitat;

    // Default constructor
    public CreatureResponse() {
    }

    // Getter for creature ID
    public Integer getId() {
        return id;
    }

    // Setter for creature ID
    public void setId(Integer id) {
        this.id = id;
    }

    // Getter for creature name
    public String getName() {
        return name;
    }

    // Setter for creature name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for creature status
    public String getStatus() {
        return status;
    }

    // Setter for creature status
    public void setStatus(String status) {
        this.status = status;
    }

    // Getter for habitat
    public HabitatResponse getHabitat() {
        return habitat;
    }

    // Setter for habitat
    public void setHabitat(HabitatResponse habitat) {
        this.habitat = habitat;
    }
}