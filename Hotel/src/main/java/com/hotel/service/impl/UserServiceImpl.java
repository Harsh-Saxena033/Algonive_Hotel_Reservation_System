package com.hotel.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hotel.model.User;
import com.hotel.repo.UserRepository;
import com.hotel.service.UserService;

@Service
public class UserServiceImpl implements UserService{
   
	@Autowired
	private UserRepository repo;

	

	

	@Autowired
	private BCryptPasswordEncoder encoder;

	public void getSignup(User user) {
	    user.setUserPassword(encoder.encode(user.getUserPassword()));
	    
	    if(user.getUserEmail().equalsIgnoreCase("saxena@gmail.com")) {
	        user.setRole("Admin");
	    } else {
	        user.setRole("User");
	    }
	    
	    repo.save(user);
	}
	
	
	
}
