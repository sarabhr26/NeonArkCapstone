package com.neonark.backend.service;

import com.neonark.backend.dto.FeedingScheduleResponse;
import com.neonark.backend.entity.FeedingSchedule;
import com.neonark.backend.repository.FeedingScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/*
 * Service layer for feeding schedule logic.
 */
@Service
public class FeedingScheduleService {

    private final FeedingScheduleRepository
            feedingScheduleRepository;

    /*
     * Constructor injection.
     */
    public FeedingScheduleService(
            FeedingScheduleRepository
                    feedingScheduleRepository
    ) {
        this.feedingScheduleRepository =
                feedingScheduleRepository;
    }

    /*
     * Return active feeding schedules.
     */
    public List<FeedingScheduleResponse>
    getActiveFeedingSchedules() {

        List<FeedingSchedule> schedules =
                feedingScheduleRepository
                        .findByActiveTrue();

        return schedules.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /*
     * Convert entity to DTO.
     */
    private FeedingScheduleResponse
    mapToResponse(
            FeedingSchedule feedingSchedule
    ) {

        FeedingScheduleResponse response =
                new FeedingScheduleResponse();

        response.setId(
                feedingSchedule.getId()
        );

        response.setCreatureId(
                feedingSchedule
                        .getCreature()
                        .getId()
        );

        response.setCreatureName(
                feedingSchedule
                        .getCreature()
                        .getName()
        );

        response.setFeedingTime(
                feedingSchedule.getFeedingTime()
        );

        response.setFood(
                feedingSchedule.getFood()
        );

        response.setInstructions(
                feedingSchedule.getInstructions()
        );

        response.setActive(
                feedingSchedule.getActive()
        );

        return response;
    }
}