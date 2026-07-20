package com.ahmedeid.clinic.service.appointment;

import com.ahmedeid.clinic.dto.appointment.request.AppointmentRequest;
import com.ahmedeid.clinic.dto.appointment.request.AppointmentSearchRequest;
import com.ahmedeid.clinic.dto.appointment.response.AppointmentResponse;
import com.ahmedeid.clinic.dto.page.response.PageResponse;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {
    void book(AppointmentRequest request);

    AppointmentResponse update(Long id,
                               AppointmentRequest request);

    AppointmentResponse cancel(Long id);

    AppointmentResponse complete(Long id);

    List<AppointmentResponse> calendar(LocalDate date);

    PageResponse<AppointmentResponse> search(
            AppointmentSearchRequest request,
            int page, int size, String sortBy, String direction);

    PageResponse<AppointmentResponse> todayAppointments(String keyword, int page, int size);
}