package com.recipehub.api.features.planner.repository;

import com.recipehub.api.features.planner.model.MealPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MealPlanRepository extends JpaRepository<MealPlan, Long> {
    List<MealPlan> findByUserIdAndMealDateBetween(Long userId, LocalDate startDate, LocalDate endDate);
}