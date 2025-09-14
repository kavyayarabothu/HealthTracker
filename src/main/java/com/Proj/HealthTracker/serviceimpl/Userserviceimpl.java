package com.Proj.HealthTracker.serviceimpl;
import org.springframework.stereotype.Service;
import com.Proj.HealthTracker.User;
import com.Proj.HealthTracker.repository.UserRepository;
import com.Proj.HealthTracker.service.UserService;

import java.util.List;

@Service
public class Userserviceimpl implements UserService{
	private final UserRepository repo;
	public Userserviceimpl(UserRepository repo) {
		this.repo = repo;
	}
	@Override
	public User addUser(User user) {
		return repo.save(user);
		
	}
	@Override
	public List<User> getAllUsers(){
		return repo.findAll();
	}

}
