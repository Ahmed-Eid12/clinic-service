package com.ahmedeid.clinic.service.payment;

import com.ahmedeid.clinic.dto.payment.request.PaymentRequest;
import com.ahmedeid.clinic.dto.payment.response.PaymentResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface PaymentService {

    void create(PaymentRequest request);

    List<PaymentResponse> history(Long invoiceId);

    String createAndReport(PaymentRequest request);
}