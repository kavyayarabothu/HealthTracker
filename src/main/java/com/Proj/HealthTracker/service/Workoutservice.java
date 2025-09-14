package com.Proj.HealthTracker.service;
import java.util.List;

import com.Proj.HealthTracker.Workout;

public interface Workoutservice {
	Workout addWorkout(Workout workout);
	List<Workout> getAllWorkouts();
	

}
