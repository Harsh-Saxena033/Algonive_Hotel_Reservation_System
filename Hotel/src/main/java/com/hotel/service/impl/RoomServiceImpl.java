package com.hotel.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.model.Guest;
import com.hotel.model.Room;
import com.hotel.repo.GuestRepository;
import com.hotel.repo.RoomRepository;
import com.hotel.service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {
   
	@Autowired
	private RoomRepository repo;
	
	@Autowired
	private GuestRepository grepo;

	
	

	public Room cancelBooking(int id) {
	  Guest g=grepo.findById(id).orElse(null);
	  
	  
	  
	  long r=g.getRoom().getRoomId();
	  Room room=repo.findById(r).orElse(null);
	  if(room == null) {
		  return null;
	  }
	  repo.deleteById(r);
	  System.out.println("Cancel booking successfully");
	  
	  return room;
	}

	public List<Room> allBooking() {
		List<Room>r1=repo.findAll();
	     return r1;
	}

	public List<Room> availableRooms() {
		List<Room> l1=repo.findAll();
		return l1;
	}

	public Room bookRoom(Room room) {
		long roomId=room.getRoomId();
		if(roomId >= 111) {
			return null;
		}
		repo.save(room);
		System.out.println("Booking Sucessfully");
		Room r=repo.findById(room.getRoomId()).orElse(null);
		return r;
		
	}
	
	
	
}
