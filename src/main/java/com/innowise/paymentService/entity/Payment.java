package com.innowise.paymentService.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "payment")
public class Payment {

    @Id
    private String id;

    @Field("user_id")
    private UUID userId;

    @Field("order_id")
    private Long orderId;

    private PaymentStatus status;

    @CreatedDate
    private LocalDateTime paymentDate;

    @Field(targetType = FieldType.DECIMAL128, name = "payment_amount")
    private BigDecimal paymentAmount;
}