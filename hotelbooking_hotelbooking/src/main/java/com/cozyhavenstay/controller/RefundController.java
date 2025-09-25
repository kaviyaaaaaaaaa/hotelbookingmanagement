package com.cozyhavenstay.controller;

import com.cozyhavenstay.entity.Refund;
import com.cozyhavenstay.service.RefundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/refunds")
public class RefundController {

    @Autowired
    private RefundService refundService;

    @PostMapping
    public Refund requestRefund(@RequestBody Refund refund) {
        return refundService.requestRefund(refund);
    }

    @GetMapping("/{id}")
    public Refund getRefundById(@PathVariable Long id) {
        return refundService.getRefundById(id);
    }

    @GetMapping("/payment/{paymentId}")
    public Refund getRefundByPayment(@PathVariable Long paymentId) {
        return refundService.getRefundByPayment(paymentId);
    }

    @GetMapping("/status/{status}")
    public List<Refund> getRefundsByStatus(@PathVariable String status) {
        return refundService.getRefundsByStatus(status);
    }

    @PutMapping("/{id}/status/{status}")
    public String updateRefundStatus(@PathVariable Long id, @PathVariable String status) {
        refundService.updateRefundStatus(id, status);
        return "Refund status updated!";
    }
}
