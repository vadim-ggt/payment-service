package com.innowise.paymentService.dto;

import com.innowise.paymentService.entity.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record GetPaymentDto(
        String id,
        Long orderId,
        Long userId,
        PaymentStatus status,
        LocalDateTime paymentDate,
        BigDecimal amount
) {}
