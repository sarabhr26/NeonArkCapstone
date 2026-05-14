package com.neonark.backend.dto;

/*
 * DTO used when returning habitat data to the client.
 */

public class HabitatResponse {

    private Integer id;
    private String name;
    private String zone;
    private Integer capacity;

    // Default constructor
    public HabitatResponse() {
    }

    // Getter for habitat ID
    public Integer getId() {
        return id;
    }

    // Setter for habitat ID
    public void setId(Integer id) {
        this.id = id;
    }

    // Getter for habitat name
    public String getName() {
        return name;
    }

    // Setter for habitat name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for habitat zone
    public String getZone() {
        return zone;
    }

    // Setter for habitat zone
    public void setZone(String zone) {
        this.zone = zone;
    }

    // Getter for habitat capacity
    public Integer getCapacity() {
        return capacity;
    }

    // Setter for habitat capacity
    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
}