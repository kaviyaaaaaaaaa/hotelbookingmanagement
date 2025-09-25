package com.cozyhavenstay.service.impl;

import com.cozyhavenstay.entity.Booking;
import com.cozyhavenstay.entity.User;
import com.cozyhavenstay.entity.Hotel;
import com.cozyhavenstay.repository.BookingRepository;
import com.cozyhavenstay.repository.UserRepository;
import com.cozyhavenstay.repository.HotelRepository;
import com.cozyhavenstay.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Booking createBooking(Booking booking) {
        booking.setStatus("Pending");
        return bookingRepository.save(booking);
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    @Override
    public List<Booking> getBookingsByUser(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        return (user != null) ? bookingRepository.findByUser(user) : null;
    }

    @Override
    public List<Booking> getBookingsByHotel(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElse(null);
        return (hotel != null) ? bookingRepository.findByHotel(hotel) : null;
    }

    @Override
    public void cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            booking.setStatus("Cancelled");
            bookingRepository.save(booking);
        }
    }
}
