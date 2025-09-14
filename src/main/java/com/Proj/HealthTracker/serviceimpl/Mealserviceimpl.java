package com.Proj.HealthTracker.serviceimpl;
import org.springframework.stereotype.Service;
import com.Proj.HealthTracker.Meal;
import com.Proj.HealthTracker.repository.MealRepository;
import com.Proj.HealthTracker.service.Mealservice;

import java.util.List;

@Service
public class Mealserviceimpl implements Mealservice{
	private final MealRepository repo;
	public Mealserviceimpl(MealRepository repo) {
		this.repo = repo;
	}
	@Override
	public Meal addMeal(Meal meal) {
		return repo.save(meal);
	}
	public List<Meal> getAllMeals(){
		return repo.findAll();
	}

}
