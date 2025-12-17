package com.hotel.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.repo.GuestRepository;
import com.hotel.service.GuestService;

@Service

public class GuestServiceImpl implements GuestService {
   
	
	@Autowired
	private GuestRepository repo;
}
