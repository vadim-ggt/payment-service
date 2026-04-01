package com.innowise.paymentService.kafka;

import com.innowise.paymentService.dto.CreatePaymentDto;
import com.innowise.paymentService.dto.event.OrderEventDto;
import com.innowise.paymentService.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentConsumer {

    private final PaymentService paymentService;

    @KafkaListener(topics = "${kafka.topics.consumer}", groupId = "${spring.kafka.consumer.group-id}")
    public void handleCreateOrderEvent(OrderEventDto eventDto) {
        log.info("Received CreateOrderEvent from Kafka: {}", eventDto);

        CreatePaymentDto createPaymentDto = new CreatePaymentDto(
                eventDto.orderId(),
                eventDto.userId(),
                eventDto.amount()
        );

        paymentService.createPayment(createPaymentDto);
    }
}