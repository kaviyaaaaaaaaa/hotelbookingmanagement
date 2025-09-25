package com.cozyhavenstay.repository;

import com.cozyhavenstay.entity.Refund;
import com.cozyhavenstay.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefundRepository extends JpaRepository<Refund, Long> {
    Optional<Refund> findByPayment(Payment payment);
    List<Refund> findByStatus(String status);
}
