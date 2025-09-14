package com.Proj.HealthTracker.service;
import java.util.List;

import com.Proj.HealthTracker.Meal;

public interface Mealservice {
	Meal addMeal(Meal meal);
	List<Meal> getAllMeals();

}
