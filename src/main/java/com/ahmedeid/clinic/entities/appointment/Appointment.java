package com.ahmedeid.clinic.entities.appointment;

import com.ahmedeid.clinic.constant.enums.AppointmentStatus;
import com.ahmedeid.clinic.entities.base.BaseEntity;
import com.ahmedeid.clinic.entities.patient.Patient;
import com.ahmedeid.clinic.entities.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(name = "appointments")
public class Appointment extends BaseEntity {

    @Column(name = "patient_id")
    private Long patientId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id",nullable = false, insertable = false, updatable = false)
    private Patient patient;

    @Column(name = "doctor_id")
    private Long doctorId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id",nullable = false, insertable = false, updatable = false)
    private User doctor;

    @Column(name = "appointment_date", nullable = false)
    private LocalDate appointmentDate;

    @Column(name = "start_time", columnDefinition = "time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", columnDefinition = "time", nullable = false)
    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private AppointmentStatus status;

    @Column(length = 1000)
    private String notes;

}