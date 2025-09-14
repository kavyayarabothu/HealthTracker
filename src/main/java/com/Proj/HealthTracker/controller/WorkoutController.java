package com.Proj.HealthTracker.controller;
import org.springframework.web.bind.annotation.*;
import com.Proj.HealthTracker.Workout;
import com.Proj.HealthTracker.service.Workoutservice;

import java.util.List;

@RestController
@RequestMapping("/Workouts")
public class WorkoutController {
	private final Workoutservice service;
	public WorkoutController (Workoutservice service) {
		this.service = service;
	}
	@PostMapping 
	public Workout addWorkout(@RequestBody Workout workout) {
		return service.addWorkout(workout);
	}
	@GetMapping
	public List<Workout> getAllWorkouts() {
		return service.getAllWorkouts();
	}

}
