package com.cozyhavenstay.service;

import com.cozyhavenstay.entity.Payment;

public interface PaymentService {
    Payment makePayment(Payment payment);
    Payment getPaymentById(Long id);
    Payment getPaymentByBooking(Long bookingId);
    void updatePaymentStatus(Long id, String status);
}
