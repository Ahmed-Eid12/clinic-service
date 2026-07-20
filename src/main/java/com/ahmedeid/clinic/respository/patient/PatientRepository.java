package com.ahmedeid.clinic.respository.patient;

import com.ahmedeid.clinic.entities.patient.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>,
        JpaSpecificationExecutor<Patient> {

    Optional<Patient> findByIdAndDeletedFalse(Long id);

    @Query("""
            select count(p)
            from Patient p
            where p.deleted = false
            """)
    Long totalPatients();
}
