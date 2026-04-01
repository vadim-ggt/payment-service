package com.innowise.paymentService.service.impl;

import com.innowise.paymentService.client.RandomNumberClient;
import com.innowise.paymentService.dao.PaymentRepository;
import com.innowise.paymentService.dto.CreatePaymentDto;
import com.innowise.paymentService.dto.GetPaymentDto;
import com.innowise.paymentService.dto.PaymentTotalResult;
import com.innowise.paymentService.dto.event.PaymentEventDto;
import com.innowise.paymentService.entity.Payment;
import com.innowise.paymentService.entity.PaymentStatus;
import com.innowise.paymentService.exception.PaymentNotFoundException;
import com.innowise.paymentService.kafka.PaymentProducer;
import com.innowise.paymentService.mapper.payment.CreatePaymentMapper;
import com.innowise.paymentService.mapper.payment.GetPaymentMapper;
import com.innowise.paymentService.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final CreatePaymentMapper createPaymentMapper;
    private final GetPaymentMapper getPaymentMapper;
    private final RandomNumberClient randomNumberClient;
    private final PaymentProducer paymentProducer;

    @Override
    public GetPaymentDto createPayment(CreatePaymentDto dto) {
        Payment payment = createPaymentMapper.toEntity(dto);
        payment.setPaymentDate(LocalDateTime.now());

        Integer randomNumber = randomNumberClient.getRandomNumber();
        if (randomNumber == 0) {
            payment.setStatus(PaymentStatus.PENDING);
        } else if (randomNumber % 2 == 0) {
            payment.setStatus(PaymentStatus.PAID);
        } else {
            payment.setStatus(PaymentStatus.FAIL);
        }

        Payment savedPayment = paymentRepository.save(payment);
        PaymentEventDto eventDto = new PaymentEventDto(
                savedPayment.getId(),
                savedPayment.getOrderId(),
                savedPayment.getUserId(),
                savedPayment.getStatus().name(),
                savedPayment.getPaymentAmount()
        );
        paymentProducer.sendPaymentCreatedEvent(eventDto);

        return getPaymentMapper.toDto(savedPayment);
    }

    @Override
    public GetPaymentDto getPaymentById(String id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id: " + id));
        return getPaymentMapper.toDto(payment);
    }

    @Override
    public Page<GetPaymentDto> getAllPayments(Pageable pageable) {
        return paymentRepository.findAll(pageable).map(getPaymentMapper::toDto);
    }

    @Override
    public void deletePayment(String id) {
        paymentRepository.deleteById(id);
    }

    @Override
    public Page<GetPaymentDto> getPaymentsByUserId(UUID userId, Pageable pageable) {
        return paymentRepository.findByUserId(userId, pageable).map(getPaymentMapper::toDto);
    }

    @Override
    public Page<GetPaymentDto> getPaymentsByOrderId(Long orderId, Pageable pageable) {
        return paymentRepository.findByOrderId(orderId, pageable).map(getPaymentMapper::toDto);
    }

    @Override
    public Page<GetPaymentDto> getPaymentsByStatus(PaymentStatus status, Pageable pageable) {
        return paymentRepository.findByStatus(status, pageable).map(getPaymentMapper::toDto);
    }

    @Override
    public BigDecimal getTotalSumForUser(UUID userId, LocalDateTime from, LocalDateTime to) {
        PaymentTotalResult result = paymentRepository.sumPaymentInPeriodForUser(userId, from, to);
        return (result != null && result.total() != null) ? result.total() : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal getTotalSumForAll(LocalDateTime from, LocalDateTime to) {
        PaymentTotalResult result = paymentRepository.sumPaymentInPeriodForAll(from, to);
        return (result != null && result.total() != null) ? result.total() : BigDecimal.ZERO;
    }
}
