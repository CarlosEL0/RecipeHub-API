package com.recipehub.api.features.planner;

import com.recipehub.api.features.planner.dto.MealPlanRequest;
import com.recipehub.api.features.planner.dto.MealPlanResponse;
import com.recipehub.api.features.planner.service.IPlannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/planner")
@RequiredArgsConstructor
public class PlannerController {

    private final IPlannerService plannerService;

    @PostMapping
    public ResponseEntity<MealPlanResponse> addToPlan(@RequestBody MealPlanRequest request) {
        return new ResponseEntity<>(plannerService.addToPlan(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MealPlanResponse>> getWeeklyPlan(
            @RequestParam Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(plannerService.getWeeklyPlan(userId, startDate, endDate));
    }

    @DeleteMapping("/{planId}")
    public ResponseEntity<Void> removeFromPlan(@PathVariable Long planId) {
        plannerService.removeFromPlan(planId);
        return ResponseEntity.noContent().build();
    }
}