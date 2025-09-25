package com.cozyhavenstay.controller;

import com.cozyhavenstay.entity.Payment;
import com.cozyhavenstay.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired // inject dep auto
    private PaymentService paymentService;

    @PostMapping
    public Payment makePayment(@RequestBody Payment payment) {
        return paymentService.makePayment(payment);
    }

    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    @GetMapping("/booking/{bookingId}")
    public Payment getPaymentByBooking(@PathVariable Long bookingId) {
        return paymentService.getPaymentByBooking(bookingId);
    }

    @PutMapping("/{id}/status/{status}")
    public String updatePaymentStatus(@PathVariable Long id, @PathVariable String status) {
        paymentService.updatePaymentStatus(id, status);
        return "Payment status updated!";
    }
}
