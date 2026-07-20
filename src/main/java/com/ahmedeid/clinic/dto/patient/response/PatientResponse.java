package com.ahmedeid.clinic.dto.patient.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PatientResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String gender;
    private LocalDate birthDate;
    private String phone;
    private String email;
    private String address;
    private String insuranceCompany;
    private String insuranceNumber;
    private String medicalHistory;

}