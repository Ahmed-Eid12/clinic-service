package com.ahmedeid.clinic.specification.patient;

import com.ahmedeid.clinic.entities.patient.Patient;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class PatientSpecificationImpl implements PatientSpecification {

    @Override
    public Specification<Patient> search(String keyword) {
        return (root, query, cb) -> {

            // Always return only non-deleted patients
            Predicate notDeleted = cb.isFalse(root.get("deleted"));

            if (keyword == null || keyword.isBlank()) {
                return notDeleted;
            }

            String value = "%" + keyword.toLowerCase() + "%";

            Predicate search = cb.or(
                    cb.like(cb.lower(root.get("firstName")), value),
                    cb.like(cb.lower(root.get("lastName")), value),
                    cb.like(cb.lower(root.get("phone")), value),
                    cb.like(cb.lower(root.get("insuranceCompany")), value)
            );
            return cb.and(notDeleted, search);
        };
    }
}
