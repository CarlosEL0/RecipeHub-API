package com.recipehub.api.features.planner.service;

import com.recipehub.api.features.planner.dto.MealPlanRequest;
import com.recipehub.api.features.planner.dto.MealPlanResponse;
import java.time.LocalDate;
import java.util.List;

public interface IPlannerService {
    MealPlanResponse addToPlan(MealPlanRequest request);

    List<MealPlanResponse> getWeeklyPlan(Long userId, LocalDate startDate, LocalDate endDate);

    void removeFromPlan(Long planId);
}