package com.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hotel.model.User;
import com.hotel.service.impl.UserServiceImpl;

@Controller
@RequestMapping("/Users")
public class UserController {
    
	@Autowired
	private UserServiceImpl service;
	
	
	@PostMapping("/Signup")
	public String getSignup(@ModelAttribute ("signup") User user) {
		service.getSignup(user);
		return "redirect:/OceanBlue/Login";
		
	}
	
	
}
