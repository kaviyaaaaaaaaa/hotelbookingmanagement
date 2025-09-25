package com.cozyhavenstay.repository;

import com.cozyhavenstay.entity.Booking;
import com.cozyhavenstay.entity.User;
import com.cozyhavenstay.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByHotel(Hotel hotel);
}
