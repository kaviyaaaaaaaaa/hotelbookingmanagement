package com.cozyhavenstay.service;

import com.cozyhavenstay.entity.Refund;
import java.util.List;

public interface RefundService {
    Refund requestRefund(Refund refund);
    Refund getRefundById(Long id);
    Refund getRefundByPayment(Long paymentId);
    List<Refund> getRefundsByStatus(String status);
    Refund updateRefundStatus(Long id, String status);
}
