package com.neonark.backend.entity;

import jakarta.persistence.*;

import java.time.Instant;

/*
 * Observation entity stores creature observations.
 */

@Entity
@Table(name = "observations")
public class Observation {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Observation notes/details
    @Column(nullable = false, length = 1000)
    private String note;

    // Observation timestamp
    @Column(name = "observed_at", nullable = false)
    private Instant observedAt;

    // Many observations belong to one creature
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creature_id", nullable = false)
    private Creature creature;

    // Default constructor
    public Observation() {
    }

    /*
     * Automatically sets timestamp before insert.
     */
    @PrePersist
    private void onCreate() {
        this.observedAt = Instant.now();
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

    // Getter for creature
    public Creature getCreature() {
        return creature;
    }

    // Setter for creature
    public void setCreature(Creature creature) {
        this.creature = creature;
    }
}