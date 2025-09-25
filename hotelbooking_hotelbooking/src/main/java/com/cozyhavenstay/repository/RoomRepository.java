package com.cozyhavenstay.repository;

import com.cozyhavenstay.entity.Room;
import com.cozyhavenstay.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotel(Hotel hotel);
    List<Room> findByAvailable(boolean available);
}
