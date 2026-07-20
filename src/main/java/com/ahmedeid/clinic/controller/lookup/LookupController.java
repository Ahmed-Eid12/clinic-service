package com.ahmedeid.clinic.controller.lookup;

import com.ahmedeid.clinic.dto.common.ApiResponse;
import com.ahmedeid.clinic.dto.lookup.AppointmentLookupResponse;
import com.ahmedeid.clinic.dto.lookup.InvoiceLookupResponse;
import com.ahmedeid.clinic.dto.lookup.LookupResponse;
import com.ahmedeid.clinic.service.lookup.LookupService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.SECURITY_REQUIREMENT;
import static com.ahmedeid.clinic.constant.messages.message.OtherMessage.SUCCESS;
import static com.ahmedeid.clinic.constant.routes.lookup.LookupRoute.*;

@RestController
@RequestMapping(BASE)
@RequiredArgsConstructor
@Tag(name = TAG)
@SecurityRequirement(name = SECURITY_REQUIREMENT)
public class LookupController {

    private final LookupService lookupService;

    @GetMapping(LOOKUP_USER)
    public ResponseEntity<ApiResponse<List<LookupResponse>>> getUsers() {

        return ResponseEntity.ok(
                ApiResponse.<List<LookupResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(lookupService.getUsers())
                        .build());
    }

    @GetMapping(LOOKUP_PATIENT)
    public ResponseEntity<ApiResponse<List<LookupResponse>>> getPatients() {

        return ResponseEntity.ok(
                ApiResponse.<List<LookupResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(lookupService.getPatients())
                        .build());
    }

    @GetMapping(LOOKUP_UNPAID_APPOINTMENTS)
    public ResponseEntity<ApiResponse<List<AppointmentLookupResponse>>> getUnpaidInvoiceAppointmentsByPatient(
            @PathVariable Long patientId
    ) {

        return ResponseEntity.ok(
                ApiResponse.<List<AppointmentLookupResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(lookupService.getUnpaidInvoiceAppointmentsByPatient(patientId))
                        .build());
    }

    @GetMapping(LOOKUP_UNPAID_INVOICES)
    public ResponseEntity<ApiResponse<List<InvoiceLookupResponse>>> getUnpaidInvoiceByPatient(
            @PathVariable Long patientId
    ) {

        return ResponseEntity.ok(
                ApiResponse.<List<InvoiceLookupResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(lookupService.getUnpaidInvoiceByPatient(patientId))
                        .build());
    }

}