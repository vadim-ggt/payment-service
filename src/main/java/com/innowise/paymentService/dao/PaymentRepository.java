package com.innowise.paymentService.dao;

import com.innowise.paymentService.dto.PaymentTotalResult;
import com.innowise.paymentService.entity.Payment;
import com.innowise.paymentService.entity.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

public interface PaymentRepository extends MongoRepository<Payment, String> {

    Page<Payment> findByUserId(UUID userId, Pageable pageable);

    Page<Payment> findByOrderId(Long orderId, Pageable pageable);

    Page<Payment> findByStatus(PaymentStatus status, Pageable pageable);

    Page<Payment> findAllByStatusIn(Collection<PaymentStatus> statuses, Pageable pageable);

    @Aggregation(pipeline = {
            "{ $match: { user_id: ?0, paymentDate: { $gte: ?1, $lte: ?2 } } }",
            "{ $group: { _id: null, total: { $sum: '$payment_amount' } } }"
    })
    PaymentTotalResult sumPaymentInPeriodForUser(UUID userId, LocalDateTime from, LocalDateTime to);

    @Aggregation(pipeline = {
            "{ $match: { paymentDate: { $gte: ?0, $lte: ?1 } } }",
            "{ $group: { _id: null, total: { $sum: '$payment_amount' } } }"
    })
    PaymentTotalResult sumPaymentInPeriodForAll(LocalDateTime from, LocalDateTime to);

}
