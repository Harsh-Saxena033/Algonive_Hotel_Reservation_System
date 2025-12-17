package com.hotel.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hotel.model.Guest;
import com.hotel.model.Room;
import com.hotel.model.User;



@Controller
@RequestMapping("/OceanBlue")
public class HotelController {
    
	@GetMapping
	public String getHome() {
		return "Home";
	}
	
	@GetMapping("/bookroom")
	public String getBookForm(Model model) {
		 Room room = new Room();
		List<Guest> guests = new ArrayList<>();
	    guests.add(new Guest());  
	    room.setGuests(guests);
		model.addAttribute("room", new Room());
		return "BookRoomForm";
	}
   
   @GetMapping("/BookingSuccess")
   public String getSuccessBooking() {
	   return "BookingSuccess";
   };
   
   
   @GetMapping("/cancelBooking")
   public String cancelBooking(Model model) {
	    model.addAttribute("guestId",new Guest());
	   
	   return "CancelBookingForm";
   };
   
   @GetMapping("/BookingNotFound")
   public String  noBookingFound() {
	   return "BookingNotFound";
   };
   
   @GetMapping("/CancelSuccessful")
   public String successCancel() {
	   return "CancelSuccessful";
   };
   
   
   @GetMapping("/allBookings")
   public String getBookings() {
	   return "AllBookings";
   }
    
   @GetMapping("/Signup")
	public String getSignup(Model model) {
		
		model.addAttribute("signup", new User());
		return "SignupForm";
	}
   
   @GetMapping("/Login")
   public String getLogin(Model model) {
	   model.addAttribute("login", new User());
	   return "LoginForm";
   }
   
   @GetMapping("/RoomsNotAvailable")
   public String roomNotAvailable() {
	   return "RoomNotAvailable";
   }
   
  
   
}
