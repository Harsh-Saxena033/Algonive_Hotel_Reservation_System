package com.hotel.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="room")
public class Room {
  
	@Id
	@GeneratedValue(generator = "room-seq")
	@SequenceGenerator(name="room-seq",initialValue=101,allocationSize=1)
	private long roomId ;
	
	private LocalDate bookingDate;
	private LocalTime bookingTime;
	
	private LocalDate leavingDate;
	private LocalTime leavingTime;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="room_id")
	private List<Guest>guests;
	
	
	public Room() {
		
	}



	



	public Room(LocalDate bookingDate, LocalTime bookingTime, LocalDate leavingDate, LocalTime leavingTime,
			List<Guest> guests) {
		
		this.bookingDate = bookingDate;
		this.bookingTime = bookingTime;
		this.leavingDate = leavingDate;
		this.leavingTime = leavingTime;
		this.guests = guests;
	}







	public long getRoomId() {
		return roomId;
	}



	public void setRoomId(long roomId) {
		this.roomId = roomId;
	}



	public LocalDate getBookingDate() {
		return bookingDate;
	}



	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}



	public LocalTime getBookingTime() {
		return bookingTime;
	}



	public void setBookingTime(LocalTime bookingTime) {
		this.bookingTime = bookingTime;
	}



	public LocalDate getLeavingDate() {
		return leavingDate;
	}



	public void setLeavingDate(LocalDate leavingDate) {
		this.leavingDate = leavingDate;
	}



	public LocalTime getLeavingTime() {
		return leavingTime;
	}



	public void setLeavingTime(LocalTime leavingTime) {
		this.leavingTime = leavingTime;
	}

   

	public List<Guest> getGuests() {
		return guests;
	}


	public void setGuests(List<Guest> guest) {
		this.guests=guest;
	}







	@Override
	public String toString() {
		return "Room [roomId=" + roomId + ", bookingDate=" + bookingDate + ", bookingTime=" + bookingTime
				+ ", leavingDate=" + leavingDate + ", leavingTime=" + leavingTime + "]";
	};
	
	
	
	
	
	
	
}
