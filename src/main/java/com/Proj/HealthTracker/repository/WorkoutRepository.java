package com.Proj.HealthTracker.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Proj.HealthTracker.Workout;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {

}
