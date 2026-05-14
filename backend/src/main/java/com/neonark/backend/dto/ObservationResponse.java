package com.neonark.backend.dto;

import java.time.Instant;

/*
 * DTO returned when observation data is requested.
 */
public class ObservationResponse {

    private Integer id;
    private String note;
    private Instant observedAt;

    // Default constructor
    public ObservationResponse() {
    }

    // Getter for ID
    public Integer getId() {
        return id;
    }

    // Setter for ID
    public void setId(Integer id) {
        this.id = id;
    }

    // Getter for note
    public String getNote() {
        return note;
    }

    // Setter for note
    public void setNote(String note) {
        this.note = note;
    }

    // Getter for observed timestamp
    public Instant getObservedAt() {
        return observedAt;
    }

    // Setter for observed timestamp
    public void setObservedAt(Instant observedAt) {
        this.observedAt = observedAt;
    }
}