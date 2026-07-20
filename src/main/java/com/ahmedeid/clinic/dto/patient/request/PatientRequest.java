package com.ahmedeid.clinic.dto.patient.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PatientRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    private String gender;
    private LocalDate birthDate;
    private String phone;

    @Email
    private String email;

    private String address;
    private String insuranceCompany;
    private String insuranceNumber;
    private String medicalHistory;

}