package com.ahmedeid.clinic.specification.patient;

import com.ahmedeid.clinic.entities.patient.Patient;
import org.springframework.data.jpa.domain.Specification;

public interface PatientSpecification {

    Specification<Patient> search(String keyword);
}