package com.hotel.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.repository.query.Param;


import com.hotel.model.Room;

public interface RoomRepository extends JpaRepository<Room, Long>{

	
    void deleteByroomId(@Param("roomId") long roomId);

	

}
