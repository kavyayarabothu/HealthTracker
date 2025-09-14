package com.Proj.HealthTracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Proj.HealthTracker.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
