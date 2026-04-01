package com.innowise.paymentService.controller;

import com.innowise.paymentService.dto.CreatePaymentDto;
import com.innowise.paymentService.dto.GetPaymentDto;
import com.innowise.paymentService.entity.PaymentStatus;
import com.innowise.paymentService.security.annotation.IsAdmin;
import com.innowise.paymentService.security.annotation.IsOwnerOrAdmin;
import com.innowise.paymentService.security.annotation.IsUserOrAdmin;
import com.innowise.paymentService.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @IsAdmin
    public ResponseEntity<GetPaymentDto> createPayment(@Valid @RequestBody CreatePaymentDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.createPayment(dto));
    }

    @GetMapping("/{id}")
    @IsOwnerOrAdmin
    public ResponseEntity<GetPaymentDto> getPaymentById(@PathVariable String id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping
    @IsAdmin
    public ResponseEntity<Page<GetPaymentDto>> getAllPayments(Pageable pageable) {
        return ResponseEntity.ok(paymentService.getAllPayments(pageable));
    }

    @DeleteMapping("/{id}")
    @IsAdmin
    public ResponseEntity<Void> deletePayment(@PathVariable String id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/user/{userId}")
    @IsAdmin
    public ResponseEntity<Page<GetPaymentDto>> getByUserId(@PathVariable UUID userId, Pageable pageable) {
        return ResponseEntity.ok(paymentService.getPaymentsByUserId(userId, pageable));
    }

    @GetMapping("/total/user/{userId}")
    @IsAdmin
    public ResponseEntity<BigDecimal> getTotalForUser(
            @PathVariable UUID userId,
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(paymentService.getTotalSumForUser(userId, from, to));
    }

    @GetMapping("/my")
    @IsUserOrAdmin
    public ResponseEntity<Page<GetPaymentDto>> getMyPayments(
            Pageable pageable,
            JwtAuthenticationToken jwtToken) {
        UUID userId = UUID.fromString(jwtToken.getToken().getSubject());
        return ResponseEntity.ok(paymentService.getPaymentsByUserId(userId, pageable));
    }

    @GetMapping("/total/my")
    @IsUserOrAdmin
    public ResponseEntity<BigDecimal> getMyTotal(
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to,
            JwtAuthenticationToken jwtToken) {
        UUID userId = UUID.fromString(jwtToken.getToken().getSubject());
        return ResponseEntity.ok(paymentService.getTotalSumForUser(userId, from, to));
    }


    @GetMapping("/order/{orderId}")
    @IsAdmin
    public ResponseEntity<Page<GetPaymentDto>> getByOrderId(@PathVariable Long orderId, Pageable pageable) {
        return ResponseEntity.ok(paymentService.getPaymentsByOrderId(orderId, pageable));
    }

    @GetMapping("/status")
    @IsAdmin
    public ResponseEntity<Page<GetPaymentDto>> getByStatus(@RequestParam PaymentStatus status, Pageable pageable) {
        return ResponseEntity.ok(paymentService.getPaymentsByStatus(status, pageable));
    }

    @GetMapping("/total/all")
    @IsAdmin
    public ResponseEntity<BigDecimal> getTotalForAll(
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(paymentService.getTotalSumForAll(from, to));
    }
}
