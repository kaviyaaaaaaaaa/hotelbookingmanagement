package com.cozyhavenstay.repository;

import com.cozyhavenstay.entity.Payment;
import com.cozyhavenstay.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByBooking(Booking booking);
}
