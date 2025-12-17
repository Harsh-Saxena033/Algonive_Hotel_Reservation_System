package com.hotel.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user")
public class User {
     
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long userId;
	private  String userName;
	@Column(unique = true)
	private String userEmail;
	private String userPassword;
	
	private String role;
	public User() {
		
	};
	
	public User(String userName,String userEmail,String userPassword,String Role) {
		this.userEmail=userEmail;
		this.userName=userName;
		this.userPassword=userPassword;
		this.role=Role;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
   
	
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", userEmail=" + userEmail + ", userPassword="
				+ userPassword + ", role=" + role + "]";
	}

	
	
	
}
