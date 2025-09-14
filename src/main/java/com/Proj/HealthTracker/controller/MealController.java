package com.Proj.HealthTracker.controller;
import org.springframework.web.bind.annotation.*;
import com.Proj.HealthTracker.Meal;
import com.Proj.HealthTracker.service.Mealservice;

import java.util.List;

@RestController
@RequestMapping("/Meals")
public class MealController {
	private final Mealservice service;
	public MealController(Mealservice service) {
		this.service = service;
	}
	@PostMapping
	public Meal addMeal(@RequestBody Meal meal) {
		return service.addMeal(meal);
	}
	@GetMapping
	public List<Meal> getAllMeals() {
		return service.getAllMeals();
	}

}
