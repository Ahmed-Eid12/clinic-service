package com.ahmedeid.clinic.controller.appointment;

import com.ahmedeid.clinic.dto.appointment.request.AppointmentRequest;
import com.ahmedeid.clinic.dto.appointment.request.AppointmentSearchRequest;
import com.ahmedeid.clinic.dto.appointment.response.AppointmentResponse;
import com.ahmedeid.clinic.dto.common.ApiResponse;
import com.ahmedeid.clinic.dto.page.response.PageResponse;
import com.ahmedeid.clinic.service.appointment.AppointmentService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.SECURITY_REQUIREMENT;
import static com.ahmedeid.clinic.constant.messages.message.OtherMessage.SUCCESS;
import static com.ahmedeid.clinic.constant.routes.appointment.AppointmentRoute.*;

@RestController
@RequestMapping(BASE)
@RequiredArgsConstructor
@Tag(name = TAG)
@SecurityRequirement(name = SECURITY_REQUIREMENT)
public class AppointmentController {

    private final AppointmentService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> book(
            @Valid @RequestBody AppointmentRequest request) {

        service.book(request);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message(SUCCESS)
                        .build());

    }

    @PutMapping(APPOINTMENT_UPDATE)
    public ResponseEntity<ApiResponse<AppointmentResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody AppointmentRequest request) {

        return ResponseEntity.ok(
                ApiResponse.<AppointmentResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.update(id, request))
                        .build());
    }

    @PutMapping(APPOINTMENT_CANCEL)
    public ResponseEntity<ApiResponse<AppointmentResponse>> cancel(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.<AppointmentResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.cancel(id))
                        .build());
    }

    @PutMapping(APPOINTMENT_COMPLETE)
    public ResponseEntity<ApiResponse<AppointmentResponse>> complete(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ApiResponse.<AppointmentResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.complete(id))
                        .build());
    }

    @GetMapping(APPOINTMENT_CALENDAR)
    public ResponseEntity<ApiResponse<List<AppointmentResponse>>> calendar(
            @RequestParam LocalDate date) {

        return ResponseEntity.ok(
                ApiResponse.<List<AppointmentResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.calendar(date))
                        .build());
    }

    @PostMapping(APPOINTMENT_SEARCH)
    public ResponseEntity<ApiResponse<PageResponse<AppointmentResponse>>> search(
            @RequestBody AppointmentSearchRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "appointmentDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                ApiResponse.<PageResponse<AppointmentResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.search(request, page, size, sortBy, direction))
                        .build());
    }

    @GetMapping(APPOINTMENT_TODAY)
    public ResponseEntity<ApiResponse<PageResponse<AppointmentResponse>>> todayAppointments(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        return ResponseEntity.ok(
                ApiResponse.<PageResponse<AppointmentResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.todayAppointments(keyword, page, size))
                        .build());
    }

}