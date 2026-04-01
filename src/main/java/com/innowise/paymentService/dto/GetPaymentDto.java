package com.innowise.paymentService.dto;

import com.innowise.paymentService.entity.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record GetPaymentDto(
        String id,
        Long orderId,
        UUID userId,
        PaymentStatus status,
        LocalDateTime paymentDate,
        BigDecimal amount
) {}
