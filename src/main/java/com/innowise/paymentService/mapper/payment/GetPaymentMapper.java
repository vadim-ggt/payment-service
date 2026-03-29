package com.innowise.paymentService.mapper.payment;

import com.innowise.paymentService.dto.GetPaymentDto;
import com.innowise.paymentService.entity.Payment;
import com.innowise.paymentService.mapper.GenericMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = GenericMapper.class)
public interface GetPaymentMapper extends GenericMapper<Payment, GetPaymentDto> {

    @Override
    @Mapping(target = "amount", source = "paymentAmount")
    GetPaymentDto toDto(Payment entity);
}
