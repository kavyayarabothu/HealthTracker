package com.Proj.HealthTracker.controller;
import org.springframework.web.bind.annotation.*;
import com.Proj.HealthTracker.User;
import com.Proj.HealthTracker.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/Reports")
public class ReportController {
	private final UserRepository userRepository;
	public ReportController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	@GetMapping
	public List<String> getAllReports(){
		List <User> users = userRepository.findAll();
		return users.stream()
				.map(user -> user.getName()+
						"|Consumed:" + user.getTotalCaloriesConsumed()+
						"|Burned:" + user.getTotalCaloriesBurned()+
						"|Balance:" + user.getTotalCaloriesBalance())
				.collect(Collectors.toList());
		
	}
	@GetMapping("/{id}")
	public String getUserReport(@PathVariable Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found"));
		return user.getName()+
				"|Consumed" + user.getTotalCaloriesConsumed()+
				"|Burned" + user.getTotalCaloriesBurned()+
				"|Balance" + user.getTotalCaloriesBalance();
	}
	

}
