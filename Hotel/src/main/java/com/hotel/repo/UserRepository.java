package com.hotel.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

	

	Optional<User>  findByuserEmail(String userEmail);

}
