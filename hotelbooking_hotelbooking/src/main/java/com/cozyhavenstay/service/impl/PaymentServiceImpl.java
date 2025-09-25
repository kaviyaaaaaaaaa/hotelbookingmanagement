package com.cozyhavenstay.service.impl;

import com.cozyhavenstay.entity.Payment;
import com.cozyhavenstay.entity.Booking;
import com.cozyhavenstay.repository.PaymentRepository;
import com.cozyhavenstay.repository.BookingRepository;
import com.cozyhavenstay.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public Payment makePayment(Payment payment) {
        payment.setStatus("Pending");
        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    @Override
    public Payment getPaymentByBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElse(null);
        return (booking != null) ? paymentRepository.findByBooking(booking).orElse(null) : null;
    }

    @Override
    public void updatePaymentStatus(Long id, String status) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(status);
        paymentRepository.save(payment);
    }
}