package com.cozyhavenstay.service.impl;

import com.cozyhavenstay.entity.Review;
import com.cozyhavenstay.entity.Hotel;
import com.cozyhavenstay.entity.User;
import com.cozyhavenstay.repository.ReviewRepository;
import com.cozyhavenstay.repository.HotelRepository;
import com.cozyhavenstay.repository.UserRepository;
import com.cozyhavenstay.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Review addReview(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewsByHotel(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElse(null);
        return (hotel != null) ? reviewRepository.findByHotel(hotel) : null;
    }

    @Override
    public List<Review> getReviewsByUser(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        return (user != null) ? reviewRepository.findByUser(user) : null;
    }
}
