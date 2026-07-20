package com.ahmedeid.clinic.entities.patient;

import com.ahmedeid.clinic.entities.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "patients")
public class Patient extends BaseEntity {

    @Column(nullable = false,length = 100)
    private String firstName;

    @Column(nullable = false,length = 100)
    private String lastName;

    @Column(length = 1)
    private Character gender;

    private LocalDate birthDate;

    @Column(length = 30)
    private String phone;

    @Column(length = 200)
    private String email;

    @Column(length = 500)
    private String address;

    @Column(length = 200)
    private String insuranceCompany;

    @Column(length = 100)
    private String insuranceNumber;

    private String medicalHistory;

}