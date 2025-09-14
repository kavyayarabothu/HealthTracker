package com.Proj.HealthTracker;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Meal {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String mealtype;
	private int calories;
	private LocalDate date;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	public Long getId() {return id;}
	public void setId(Long id) {this.id = id;}
	
	public String getMealtype() {return mealtype;}
	public void setMealtype(String mealtype) {this.mealtype = mealtype;}
	
	public int getCalories() {return calories;}
    public void setCalories(int calories){this.calories = calories;}
    
    public LocalDate getDate() {return date;}
    public void setDate(LocalDate date) {this.date = date;}
 
    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}
}
