package com.innowise.paymentService.controller;

import com.innowise.paymentService.dto.CreatePaymentDto;
import com.innowise.paymentService.dto.GetPaymentDto;
import com.innowise.paymentService.entity.PaymentStatus;
import com.innowise.paymentService.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<GetPaymentDto> createPayment(@Valid @RequestBody CreatePaymentDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.createPayment(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetPaymentDto> getPaymentById(@PathVariable String id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping
    public ResponseEntity<Page<GetPaymentDto>> getAllPayments(Pageable pageable) {
        return ResponseEntity.ok(paymentService.getAllPayments(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable String id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Page<GetPaymentDto>> getByUserId(@PathVariable Long userId, Pageable pageable) {
        return ResponseEntity.ok(paymentService.getPaymentsByUserId(userId, pageable));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<Page<GetPaymentDto>> getByOrderId(@PathVariable Long orderId, Pageable pageable) {
        return ResponseEntity.ok(paymentService.getPaymentsByOrderId(orderId, pageable));
    }

    @GetMapping("/status")
    public ResponseEntity<Page<GetPaymentDto>> getByStatus(@RequestParam PaymentStatus status, Pageable pageable) {
        return ResponseEntity.ok(paymentService.getPaymentsByStatus(status, pageable));
    }

    @GetMapping("/total/user/{userId}")
    public ResponseEntity<BigDecimal> getTotalForUser(
            @PathVariable Long userId,
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(paymentService.getTotalSumForUser(userId, from, to));
    }

    @GetMapping("/total/all")
    public ResponseEntity<BigDecimal> getTotalForAll(
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(paymentService.getTotalSumForAll(from, to));
    }
}
