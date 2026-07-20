package com.ahmedeid.clinic.specification.appointment;

import com.ahmedeid.clinic.dto.appointment.request.AppointmentSearchRequest;
import com.ahmedeid.clinic.entities.appointment.Appointment;
import com.ahmedeid.clinic.entities.patient.Patient;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;

@Service
@RequiredArgsConstructor
public class AppointmentSpecificationImpl implements AppointmentSpecification {

    private static final String APPOINTMENT_DATE = "appointmentDate";
    private static final String PATIENT = "patient";
    private static final String FIRST_NAME = "firstName";
    private static final String LAST_NAME = "lastName";

    @Override
    public Specification<Appointment> search(AppointmentSearchRequest request) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            // Soft Delete
            predicate = cb.and(
                    predicate,
                    cb.isFalse(root.get("deleted"))
            );

            if (request.getPatientId() != null) {
                predicate = cb.and(
                        predicate,
                        cb.equal(
                                root.get("patientId"), request.getPatientId()
                        )
                );
            }

            if (request.getDoctorId() != null) {

                predicate = cb.and(
                        predicate,
                        cb.equal(
                                root.get("doctorId"), request.getDoctorId()
                        )
                );
            }

            if (request.getStatus() != null && !request.getStatus().isBlank()) {

                predicate = cb.and(
                        predicate,
                        cb.equal(
                                root.get("status"), request.getStatus()
                        )
                );
            }

            if (request.getFromDate() != null) {
                predicate = cb.and(
                        predicate,
                        cb.greaterThanOrEqualTo(
                                root.get(APPOINTMENT_DATE),
                                request.getFromDate()
                        )
                );
            }

            if (request.getToDate() != null) {
                predicate = cb.and(
                        predicate,
                        cb.lessThanOrEqualTo(
                                root.get(APPOINTMENT_DATE),
                                request.getToDate()
                        )
                );
            }

            if (request.getKeyword() != null &&
                    !request.getKeyword().isBlank()) {

                String keyword = "%" + request.getKeyword().toLowerCase() + "%";

                predicate = cb.and(
                        predicate,
                        cb.or(

                                cb.like(
                                        cb.lower(
                                                root.get(PATIENT)
                                                        .get(FIRST_NAME)
                                        ),
                                        keyword
                                ),

                                cb.like(
                                        cb.lower(
                                                root.get(PATIENT)
                                                        .get(LAST_NAME)
                                        ),
                                        keyword
                                ),

                                cb.like(
                                        cb.lower(
                                                root.get("doctor")
                                                        .get("fullName")
                                        ),
                                        keyword
                                )
                        )
                );
            }

            return predicate;
        };
    }

    public Specification<Appointment> todayAppointments(String keyword) {

        return (root, query, cb) -> {

            query.orderBy(
                    cb.asc(root.get(APPOINTMENT_DATE)),
                    cb.asc(root.get("startTime"))
            );

            Predicate predicate = cb.conjunction();

            // Soft delete
            predicate = cb.and(predicate,
                    cb.isFalse(root.get("deleted")));

            // Today only
            predicate = cb.and(predicate,
                    cb.equal(root.get(APPOINTMENT_DATE), LocalDate.now(ZoneId.systemDefault())));

            // Patient name search
            if (keyword != null && !keyword.isBlank()) {

                Join<Appointment, Patient> patient =
                        root.join(PATIENT, JoinType.LEFT);

                String search = "%" + keyword.toLowerCase() + "%";

                predicate = cb.and(
                        predicate,
                        cb.or(
                                cb.like(cb.lower(patient.get(FIRST_NAME)), search),
                                cb.like(cb.lower(patient.get(LAST_NAME)), search),
                                cb.like(
                                        cb.lower(
                                                cb.concat(
                                                        cb.concat(patient.get(FIRST_NAME), " "),
                                                        patient.get(LAST_NAME)
                                                )
                                        ),
                                        search
                                )
                        )
                );
            }

            return predicate;
        };
    }

}