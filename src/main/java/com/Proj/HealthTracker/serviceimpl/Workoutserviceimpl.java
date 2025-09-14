package com.Proj.HealthTracker.serviceimpl;
import org.springframework.stereotype.Service;
import com.Proj.HealthTracker.Workout;
import com.Proj.HealthTracker.repository.WorkoutRepository;
import com.Proj.HealthTracker.service.Workoutservice;

import java.util.List;

@Service
public class Workoutserviceimpl implements Workoutservice{
	private final WorkoutRepository repo;
	public Workoutserviceimpl(WorkoutRepository repo) {
		this.repo = repo;
	}
	@Override
	public Workout addWorkout(Workout workout) {
		return repo.save(workout);
	}
	@Override
	public List<Workout>getAllWorkouts(){
		return repo.findAll();
	}

}

