package com.neonark.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

/*
 * Habitat entity represents the habitats table in PostgreSQL.
 */

@Entity
@Table(
        name = "habitats",
        uniqueConstraints = @UniqueConstraint(columnNames = {"name"})
)
public class Habitat {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Habitat name is required
    @Column(nullable = false)
    private String name;

    // Example: Desert, Forest, Arctic
    private String zone;

    // Maximum creature capacity
    @Column(nullable = false)
    private Integer capacity;

    // Creation timestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // Default constructor
    public Habitat() {
    }

    /*
     * Automatically runs before insert.
     */
    @PrePersist
    private void onCreate() {
        this.createdAt = Instant.now();
    }

    // Getter for ID
    public Integer getId() {
        return id;
    }

    // Setter for ID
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

    // Getter for creation timestamp
    public Instant getCreatedAt() {
        return createdAt;
    }
}