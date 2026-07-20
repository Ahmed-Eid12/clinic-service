package com.ahmedeid.clinic.controller.patient;

import com.ahmedeid.clinic.dto.common.ApiResponse;
import com.ahmedeid.clinic.dto.page.response.PageResponse;
import com.ahmedeid.clinic.dto.patient.request.PatientRequest;
import com.ahmedeid.clinic.dto.patient.response.PatientResponse;
import com.ahmedeid.clinic.service.patient.PatientService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.SECURITY_REQUIREMENT;
import static com.ahmedeid.clinic.constant.messages.message.OtherMessage.PATIENT_DELETED;
import static com.ahmedeid.clinic.constant.messages.message.OtherMessage.SUCCESS;
import static com.ahmedeid.clinic.constant.routes.patient.PatientRoute.*;

@RestController
@RequestMapping(BASE)
@RequiredArgsConstructor
@Tag(name = TAG)
@SecurityRequirement(name = SECURITY_REQUIREMENT)
public class PatientController {

    private final PatientService service;

    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponse>> create(
            @Valid @RequestBody PatientRequest request) {

        return ResponseEntity.ok(
                ApiResponse.<PatientResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.create(request))
                        .build());
    }

    @PutMapping(BY_ID)
    public ResponseEntity<ApiResponse<PatientResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequest request) {

        return ResponseEntity.ok(
                ApiResponse.<PatientResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.update(id, request))
                        .build());
    }

    @GetMapping(BY_ID)
    public ResponseEntity<ApiResponse<PatientResponse>> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.<PatientResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.findById(id))
                        .build());
    }

    @DeleteMapping(BY_ID)
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message(PATIENT_DELETED)
                        .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PatientResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                ApiResponse.<PageResponse<PatientResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.search(keyword,
                                page,
                                size,
                                sortBy,
                                direction))
                        .build());
    }

}