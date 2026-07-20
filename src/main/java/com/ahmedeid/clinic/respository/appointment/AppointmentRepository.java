package com.ahmedeid.clinic.respository.appointment;

import com.ahmedeid.clinic.entities.appointment.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long>
        , JpaSpecificationExecutor<Appointment> {
    Optional<Appointment> findByIdAndDeletedFalse(Long id);

    List<Appointment> findByAppointmentDateOrderByStartTime(LocalDate appointmentDate);

    @Query("""
            select
            case when count(a) > 0 then true else false end
            from Appointment a
            where a.doctorId = :doctorId
            and a.appointmentDate = :date
            and a.status <> 'CANCELLED'
            and (a.startTime < CAST(:endTime AS TIME)
                  and
                  a.endTime > CAST(:startTime AS TIME))
            """)
    boolean existsOverlappingAppointment(
            @Param("doctorId") Long doctorId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime
    );

    @Query("""
            select count(a)
            from Appointment a
            where a.deleted = false
            and a.appointmentDate = :today
            """)
    Long todayAppointments(@Param("today") LocalDate today);

    @Query("""
                SELECT a
                FROM Appointment a
                left join fetch a.patient p
                left join fetch a.doctor d
                LEFT JOIN Invoice i ON i.appointmentId = a.id
                WHERE a.patientId = :patientId
                AND (i.id IS NULL or i.paymentStatus <> 'PAID')
                AND a.deleted = false
                AND p.deleted = false
                ORDER BY a.appointmentDate DESC, a.startTime DESC
            """)
    List<Appointment> findAppointmentsByPatientId(Long patientId);

}