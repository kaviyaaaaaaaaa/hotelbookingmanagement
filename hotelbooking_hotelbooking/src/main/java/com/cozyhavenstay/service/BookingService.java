package com.cozyhavenstay.service;

import com.cozyhavenstay.entity.Booking;
import java.util.List;

public interface BookingService {
    Booking createBooking(Booking booking);
    Booking getBookingById(Long id);
    List<Booking> getBookingsByUser(Long userId);
    List<Booking> getBookingsByHotel(Long hotelId);
    void cancelBooking(Long id);
}
