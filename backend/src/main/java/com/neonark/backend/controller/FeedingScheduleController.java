package com.neonark.backend.controller;

import com.neonark.backend.dto.FeedingScheduleResponse;
import com.neonark.backend.service.FeedingScheduleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/*
 * Controller for feeding schedule routes.
 */
@RestController
public class FeedingScheduleController {

    private final FeedingScheduleService
            feedingScheduleService;

    /*
     * Constructor injection.
     */
    public FeedingScheduleController(
            FeedingScheduleService
                    feedingScheduleService
    ) {
        this.feedingScheduleService =
                feedingScheduleService;
    }

    /*
     * GET /api/feedings
     * Return active feeding schedules.
     */
    @GetMapping("/api/feedings")
    public List<FeedingScheduleResponse>
    getActiveFeedings() {

        return feedingScheduleService
                .getActiveFeedingSchedules();
    }
}