package com.neonark.backend.repository;

import com.neonark.backend.entity.FeedingSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * Repository for feeding schedule database operations.
 */
@Repository
public interface FeedingScheduleRepository
        extends JpaRepository<FeedingSchedule, Integer> {

    /*
     * Return active feeding schedules.
     */
    List<FeedingSchedule> findByActiveTrue();
}