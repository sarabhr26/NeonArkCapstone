package com.neonark.backend.entity;

import jakarta.persistence.*;

import java.time.LocalTime;

/*
 * FeedingSchedule entity represents scheduled creature feedings.
 */
@Entity
@Table(name = "feeding_schedules")
public class FeedingSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creature_id", nullable = false)
    private Creature creature;

    @Column(name = "feeding_time", nullable = false)
    private LocalTime feedingTime;

    @Column(nullable = false)
    private String food;

    private String instructions;

    @Column(nullable = false)
    private Boolean active = true;

    public FeedingSchedule() {
    }

    public Integer getId() {
        return id;
    }

    public Creature getCreature() {
        return creature;
    }

    public LocalTime getFeedingTime() {
        return feedingTime;
    }

    public String getFood() {
        return food;
    }

    public String getInstructions() {
        return instructions;
    }

    public Boolean getActive() {
        return active;
    }
}