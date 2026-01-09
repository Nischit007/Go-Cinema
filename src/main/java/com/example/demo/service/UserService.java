package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.provisioning.UserDetailsManagerResourceFactoryBean;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

public class UserService {
	
	@Autowired
	private UserRepository userRepository;

	public boolean isEmailExists(String email) {
		return userRepository.existsByEmail(email);
	}

	public User createUser(User user) {
		return userRepository.save(user);
	}

	public User findByEmail(String email) {
		return userRepository.findByEmail(email);
	}
	
	public User findById(Long id) {
		return userRepository.findById(id)
				   .orElseThrow(() -> new RuntimeException("User not found"));
				
	}

}
