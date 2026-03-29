package com.innowise.paymentService.service;

import com.innowise.paymentService.dto.CreatePaymentDto;
import com.innowise.paymentService.dto.GetPaymentDto;
import com.innowise.paymentService.entity.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PaymentService {

    GetPaymentDto createPayment(CreatePaymentDto dto);

    GetPaymentDto getPaymentById(String id);

    Page<GetPaymentDto> getAllPayments(Pageable pageable);

    void deletePayment(String id);

    Page<GetPaymentDto> getPaymentsByUserId(Long userId, Pageable pageable);

    Page<GetPaymentDto> getPaymentsByOrderId(Long orderId, Pageable pageable);

    Page<GetPaymentDto> getPaymentsByStatus(PaymentStatus status, Pageable pageable);

    BigDecimal getTotalSumForUser(Long userId, LocalDateTime from, LocalDateTime to);

    BigDecimal getTotalSumForAll(LocalDateTime from, LocalDateTime to);
}
