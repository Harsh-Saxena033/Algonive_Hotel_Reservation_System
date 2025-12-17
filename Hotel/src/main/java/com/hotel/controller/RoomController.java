package com.hotel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hotel.model.Room;
import com.hotel.service.impl.RoomServiceImpl;

@Controller
@RequestMapping("/Rooms")
public class RoomController {
  
	@Autowired
	private RoomServiceImpl service;
	
	
	@PostMapping("/bookRoom")
	public String bookRoom(@ModelAttribute ("room") Room room) {
		Room r=service.bookRoom(room);
		if(r==null) {
			return "redirect:/OceanBlue/RoomsNotAvailable";
		}
		return "redirect:/OceanBlue/BookingSuccess";
	};
	
	
	@PostMapping("/cancelBooking")
	public String cancelBooking(@RequestParam ("guestId") int  id) {
		Room room=service.cancelBooking(id);
		if(room == null) {
			return "redirect:/OceanBlue/BookingNotFound";
		};
		return "redirect:/OceanBlue/CancelSuccessful";
		
		
	};
	
	@GetMapping("/allBookings")
	public String getAll(Model model) {
		List<Room>r1=service.allBooking();
		if(r1.isEmpty()) {
			return "redirect:/OceanBlue/NoBookings";
		}
		model.addAttribute("bookings", r1);
		return "allBookings";
		
	}
	
	@GetMapping("/checkRooms")
	public String getAvailable(Model model) {
		List<Room>l1=service.allBooking();
		model.addAttribute("available", l1);
		 model.addAttribute("totalRooms", 10); 
		return "AvailbleRooms";
	}
	
}
