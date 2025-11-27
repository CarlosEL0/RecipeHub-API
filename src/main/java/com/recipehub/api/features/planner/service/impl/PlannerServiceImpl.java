package com.recipehub.api.features.planner.service.impl;

import com.recipehub.api.features.planner.MealPlanMapper;
import com.recipehub.api.features.planner.dto.MealPlanRequest;
import com.recipehub.api.features.planner.dto.MealPlanResponse;
import com.recipehub.api.features.planner.model.MealPlan;
import com.recipehub.api.features.planner.repository.MealPlanRepository;
import com.recipehub.api.features.planner.service.IPlannerService;
import com.recipehub.api.features.recipe.model.Recipe;
import com.recipehub.api.features.recipe.repository.RecipeRepository;
import com.recipehub.api.features.user.model.User;
import com.recipehub.api.features.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlannerServiceImpl implements IPlannerService {

    private final MealPlanRepository mealPlanRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;
    private final MealPlanMapper mealPlanMapper;

    @Override
    public MealPlanResponse addToPlan(MealPlanRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Recipe recipe = recipeRepository.findById(request.getRecipeId())
                .orElseThrow(() -> new RuntimeException("Receta no encontrada"));

        MealPlan mealPlan = new MealPlan();
        mealPlan.setUser(user);
        mealPlan.setRecipe(recipe);
        mealPlan.setMealDate(request.getDate());
        mealPlan.setMealType(request.getMealType());

        MealPlan savedPlan = mealPlanRepository.save(mealPlan);
        return mealPlanMapper.toResponse(savedPlan);
    }

    @Override
    public List<MealPlanResponse> getWeeklyPlan(Long userId, LocalDate startDate, LocalDate endDate) {
        return mealPlanRepository.findByUserIdAndMealDateBetween(userId, startDate, endDate)
                .stream()
                .map(mealPlanMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void removeFromPlan(Long planId) {
        mealPlanRepository.deleteById(planId);
    }
}