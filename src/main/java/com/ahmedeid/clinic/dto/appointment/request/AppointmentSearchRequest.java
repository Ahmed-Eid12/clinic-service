package com.ahmedeid.clinic.dto.appointment.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AppointmentSearchRequest {

    private Long patientId;
    private Long doctorId;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String status;
    private String keyword;
}