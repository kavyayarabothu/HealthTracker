package com.Proj.HealthTracker;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private int age;
	private String gender;
	
	@OneToMany(mappedBy ="user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Workout> workouts= new ArrayList<>();
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Meal> meals = new ArrayList<>();
	
	public int getTotalCaloriesConsumed() {
		return meals.stream().mapToInt(Meal::getCalories).sum();
	}
	public int getTotalCaloriesBurned() {
		return workouts.stream().mapToInt(Workout::getCalories).sum();
	}
	public int getTotalCaloriesBalance() {
		return getTotalCaloriesConsumed() - getTotalCaloriesBurned();
	}
	
	public Long getId(){return id;}
	public void setId(Long id) {this.id = id;}
	
	public String getName() {return name;}
	public void setName(String name) {this.name = name;}
	
	public int getAge() {return age;}
	public void setAge(int age) {this.age = age;}
	
	public String getGender() {return gender;}
	public void setGender(String gender) {this.gender = gender;}
	

}
