package com.ahmedeid.clinic.specification.appointment;

import com.ahmedeid.clinic.dto.appointment.request.AppointmentSearchRequest;
import com.ahmedeid.clinic.entities.appointment.Appointment;
import org.springframework.data.jpa.domain.Specification;

public interface AppointmentSpecification {

    Specification<Appointment> search(AppointmentSearchRequest request);

    Specification<Appointment> todayAppointments(String keyword);
}