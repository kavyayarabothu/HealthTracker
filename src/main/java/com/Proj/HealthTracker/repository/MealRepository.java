package com.Proj.HealthTracker.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Proj.HealthTracker.Meal;

public interface MealRepository extends JpaRepository<Meal, Long>{

}
