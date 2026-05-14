package com.neonark.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

/*
 * Creature entity represents creatures stored in the system.
 */

@Entity
@Table(name = "creatures")
public class Creature {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Creature name is required
    @Column(nullable = false)
    private String name;

    // Many creatures can belong to one habitat
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "habitat_id")
    private Habitat habitat;

    // Creature status stored as enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CreatureStatus status;

    // Soft delete timestamp
    @Column(name = "removed_at")
    private Instant removedAt;

    // Creation timestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // Update timestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    // Default constructor
    public Creature() {
    }

    /*
     * Automatically runs before insert.
     */
    @PrePersist
    private void onCreate() {
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    /*
     * Automatically runs before update.
     */
    @PreUpdate
    private void onUpdate() {
        this.updatedAt = Instant.now();
    }

    // Getter for ID
    public Integer getId() {
        return id;
    }

    // Setter for ID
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

    // Getter for habitat
    public Habitat getHabitat() {
        return habitat;
    }

    // Setter for habitat
    public void setHabitat(Habitat habitat) {
        this.habitat = habitat;
    }

    // Getter for creature status
    public CreatureStatus getStatus() {
        return status;
    }

    // Setter for creature status
    public void setStatus(CreatureStatus status) {
        this.status = status;
    }

    // Getter for removed timestamp
    public Instant getRemovedAt() {
        return removedAt;
    }

    // Setter for removed timestamp
    public void setRemovedAt(Instant removedAt) {
        this.removedAt = removedAt;
    }

    // Getter for creation timestamp
    public Instant getCreatedAt() {
        return createdAt;
    }

    // Getter for update timestamp
    public Instant getUpdatedAt() {
        return updatedAt;
    }
}