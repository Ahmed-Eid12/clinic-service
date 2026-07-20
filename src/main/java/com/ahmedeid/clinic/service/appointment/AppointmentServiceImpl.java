package com.ahmedeid.clinic.service.appointment;

import com.ahmedeid.clinic.dto.appointment.request.AppointmentRequest;
import com.ahmedeid.clinic.dto.appointment.request.AppointmentSearchRequest;
import com.ahmedeid.clinic.dto.appointment.response.AppointmentResponse;
import com.ahmedeid.clinic.dto.page.response.PageResponse;
import com.ahmedeid.clinic.entities.appointment.Appointment;
import com.ahmedeid.clinic.exception.AppManagementException;
import com.ahmedeid.clinic.mapper.appointment.AppointmentMapper;
import com.ahmedeid.clinic.respository.appointment.AppointmentRepository;
import com.ahmedeid.clinic.specification.appointment.AppointmentSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.DESC;
import static com.ahmedeid.clinic.constant.enums.AppointmentStatus.*;
import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.APPOINTMENT_DOCTOR_BOOKED;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repository;
    private final AppointmentMapper mapper;
    private final AppointmentSpecification appointmentSpecification;

    @Override
    public void book(AppointmentRequest request) {
        log.info("create appointment");

        boolean booked =
                repository.existsOverlappingAppointment(
                        request.getDoctorId(),
                        request.getAppointmentDate(),
                        request.getStartTime(),
                        request.getEndTime()
                );

        if (booked) {
            throw new AppManagementException(APPOINTMENT_DOCTOR_BOOKED);
        }

        Appointment appointment = mapper.toEntity(request);
        appointment.setPatientId(request.getPatientId());
        appointment.setDoctorId(request.getDoctorId());
        appointment.setStatus(BOOKED);
        appointment.setCreatedAt(LocalDateTime.now(ZoneId.systemDefault()));

        repository.save(appointment);
    }

    @Override
    public AppointmentResponse update(Long id, AppointmentRequest request) {
        log.info("update appointment");

        Appointment appointment = repository.findByIdAndDeletedFalse(id)
                .orElseThrow();

        mapper.update(appointment, request);

        appointment.setPatientId(request.getPatientId());
        appointment.setDoctorId(request.getDoctorId());

        repository.save(appointment);

        return mapper.toResponse(appointment);
    }

    @Override
    public AppointmentResponse cancel(Long id) {
        log.info("cancel appointment");
        Appointment appointment = repository.findByIdAndDeletedFalse(id)
                .orElseThrow();

        appointment.setStatus(CANCELLED);

        repository.save(appointment);

        return mapper.toResponse(appointment);
    }

    @Override
    public AppointmentResponse complete(Long id) {
        log.info("complete appointment");
        Appointment appointment = repository.findByIdAndDeletedFalse(id)
                .orElseThrow();

        appointment.setStatus(COMPLETED);

        repository.save(appointment);

        return mapper.toResponse(appointment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> calendar(LocalDate date) {

        return repository
                .findByAppointmentDateOrderByStartTime(date)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public PageResponse<AppointmentResponse> search(
            AppointmentSearchRequest request, int page, int size
            , String sortBy, String direction) {
        log.info("search appointment");

        Sort sort = direction.equalsIgnoreCase(DESC)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        Page<Appointment> result =
                repository.findAll(
                        appointmentSpecification.search(request),
                        pageable);

        return PageResponse.<AppointmentResponse>builder()
                .content(
                        result.stream()
                                .map(mapper::toResponse)
                                .toList()
                )
                .page(result.getNumber())
                .size(result.getSize())
                .totalElements(result.getTotalElements())
                .totalPages(result.getTotalPages())
                .first(result.isFirst())
                .last(result.isLast())
                .build();
    }

    @Override
    public PageResponse<AppointmentResponse> todayAppointments(String keyword, int page, int size) {

        Sort sort = Sort.by("appointmentDate", "startTime").ascending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        Page<Appointment> appointments = repository.findAll(
                appointmentSpecification.todayAppointments(keyword),
                pageable
        );

        return PageResponse.<AppointmentResponse>builder()
                .content(
                        appointments.stream()
                                .map(mapper::toResponse)
                                .toList()
                )
                .page(appointments.getNumber())
                .size(appointments.getSize())
                .totalElements(appointments.getTotalElements())
                .totalPages(appointments.getTotalPages())
                .first(appointments.isFirst())
                .last(appointments.isLast())
                .build();
    }

}