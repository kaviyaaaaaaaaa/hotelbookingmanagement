package com.cozyhavenstay.service.impl;

import com.cozyhavenstay.entity.Refund;
import com.cozyhavenstay.entity.Payment;
import com.cozyhavenstay.repository.RefundRepository;
import com.cozyhavenstay.repository.PaymentRepository;
import com.cozyhavenstay.service.RefundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RefundServiceImpl implements RefundService {

    @Autowired
    private RefundRepository refundRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public Refund requestRefund(Refund refund) {
        refund.setStatus("Pending");
        refund.setRefundDate(LocalDate.now());
        return refundRepository.save(refund);
    }

    @Override
    public Refund getRefundById(Long id) {
        return refundRepository.findById(id).orElse(null);
    }

    @Override
    public Refund getRefundByPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId).orElse(null);
        return (payment != null) ? refundRepository.findByPayment(payment).orElse(null) : null;
    }

    @Override
    public List<Refund> getRefundsByStatus(String status) {
        return refundRepository.findByStatus(status);
    }

    @Override
    public Refund updateRefundStatus(Long id, String status) {
        Refund refund = refundRepository.findById(id).orElse(null);
        if (refund != null) {
            refund.setStatus(status);
            refundRepository.save(refund);
        }
        return refund;
    }
}
