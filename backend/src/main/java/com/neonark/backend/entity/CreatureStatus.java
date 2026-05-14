package com.neonark.backend.entity;

/*
 * Enum representing allowed creature statuses.
 */

public enum CreatureStatus {

    // Creature is active in the system
    ACTIVE,

    // Creature recently entered intake
    INTAKE,

    // Creature was soft deleted / removed
    REMOVED
}