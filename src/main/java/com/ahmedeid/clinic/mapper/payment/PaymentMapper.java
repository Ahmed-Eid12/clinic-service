package com.ahmedeid.clinic.mapper.payment;

import com.ahmedeid.clinic.dto.payment.response.PaymentResponse;
import com.ahmedeid.clinic.entities.payment.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "patientName",
            expression = "java(payment.getInvoice().getPatient().getFirstName()+\" \"+payment.getInvoice().getPatient().getLastName())")
    PaymentResponse toResponse(Payment payment);

}