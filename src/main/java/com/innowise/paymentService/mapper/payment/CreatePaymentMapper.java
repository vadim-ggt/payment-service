package com.innowise.paymentService.mapper.payment;

import com.innowise.paymentService.dto.CreatePaymentDto;
import com.innowise.paymentService.entity.Payment;
import com.innowise.paymentService.mapper.GenericMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = GenericMapper.class)
public interface CreatePaymentMapper extends GenericMapper<Payment, CreatePaymentDto> {

    @Override
    @Mapping(target = "paymentAmount", source = "amount")
    Payment toEntity(CreatePaymentDto dto);
}
