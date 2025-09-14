package com.Proj.HealthTracker.service;
import java.util.List;

import com.Proj.HealthTracker.User;

public interface UserService {
	User addUser(User user);
	List<User> getAllUsers();

}
