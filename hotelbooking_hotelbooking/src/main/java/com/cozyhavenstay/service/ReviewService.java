package com.cozyhavenstay.service;

import com.cozyhavenstay.entity.Review;
import java.util.List;

public interface ReviewService {
    Review addReview(Review review);
    List<Review> getReviewsByHotel(Long hotelId);
    List<Review> getReviewsByUser(Long userId);
}
