package com.ahmedeid.clinic.controller.payment;

import com.ahmedeid.clinic.dto.common.ApiResponse;
import com.ahmedeid.clinic.dto.payment.request.PaymentRequest;
import com.ahmedeid.clinic.dto.payment.response.PaymentResponse;
import com.ahmedeid.clinic.service.payment.PaymentService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.SECURITY_REQUIREMENT;
import static com.ahmedeid.clinic.constant.messages.message.OtherMessage.SUCCESS;
import static com.ahmedeid.clinic.constant.routes.payment.PaymentRoute.*;

@RestController
@RequestMapping(BASE)
@RequiredArgsConstructor
@Tag(name = TAG)
@SecurityRequirement(name = SECURITY_REQUIREMENT)
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @Valid @RequestBody PaymentRequest request) {

        paymentService.create(request);
        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message(SUCCESS)
                        .build());
    }

    @PostMapping(PAY_REPORT)
    public ResponseEntity<ApiResponse<String>> createAndReport(
            @Valid @RequestBody PaymentRequest request) {

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(paymentService.createAndReport(request))
                        .build());
    }

    @GetMapping(GET_INVOICES)
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> history(
            @PathVariable Long invoiceId) {

        return ResponseEntity.ok(
                ApiResponse.<List<PaymentResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(paymentService.history(invoiceId))
                        .build());
    }

}