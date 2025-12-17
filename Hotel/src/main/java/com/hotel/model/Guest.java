package com.hotel.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="guests")
public class Guest {
   
	@Id
	@GeneratedValue(generator = "guest-seq")
	@SequenceGenerator(name="guest-seq",initialValue = 1,allocationSize = 1)
	private int guestId;
	private int numberofGuest;
	private String name;
	private int age;
	private String address;
	private String contactNumber;
	
	@ManyToOne
	@JoinColumn(name="room_id")
	private Room room;
	
	
	public Guest() {
		
	}



	


	public Guest(int numberofGuest, String name, int age, String address, String contactNumber, Room room) {
		
		this.numberofGuest = numberofGuest;
		this.name = name;
		this.age = age;
		this.address = address;
		this.contactNumber = contactNumber;
		this.room = room;
	}






	public Room getRoom() {
		return room;
	}






	public void setRoom(Room room) {
		this.room = room;
	}






	public int getGuestId() {
		return guestId;
	}



	public void setGuestId(int guestId) {
		this.guestId = guestId;
	}



	public int getNumberofGuest() {
		return numberofGuest;
	}



	public void setNumberofGuest(int numberofGuest) {
		this.numberofGuest = numberofGuest;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getAge() {
		return age;
	}



	public void setAge(int age) {
		this.age = age;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}



	public String getContactNumber() {
		return contactNumber;
	}



	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}



	@Override
	public String toString() {
		return "Guest [guestId=" + guestId + ", numberofGuest=" + numberofGuest + ", name=" + name + ", age=" + age
				+ ", address=" + address + ", contactNumber=" + contactNumber + "]";
	};
	
	
	
	
	
	
	
	
}
