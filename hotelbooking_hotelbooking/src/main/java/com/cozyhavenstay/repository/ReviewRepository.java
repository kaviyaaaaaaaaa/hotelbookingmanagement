package com.cozyhavenstay.repository;

import com.cozyhavenstay.entity.Review;
import com.cozyhavenstay.entity.Hotel;
import com.cozyhavenstay.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByHotel(Hotel hotel);
    List<Review> findByUser(User user);
}
