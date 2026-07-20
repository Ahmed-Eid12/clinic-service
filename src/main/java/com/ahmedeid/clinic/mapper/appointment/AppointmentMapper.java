package com.ahmedeid.clinic.mapper.appointment;

import com.ahmedeid.clinic.dto.appointment.request.AppointmentRequest;
import com.ahmedeid.clinic.dto.appointment.response.AppointmentResponse;
import com.ahmedeid.clinic.dto.lookup.AppointmentLookupResponse;
import com.ahmedeid.clinic.entities.appointment.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    @Mapping(target = "patientName",
            expression = "java(entity.getPatient().getFirstName()+\" \"+entity.getPatient().getLastName())")
    @Mapping(target = "doctorName", expression = "java(entity.getDoctor().getFullName())")
    @Mapping(target = "patientId", source = "patient.id")
    @Mapping(target = "doctorId", source = "doctor.id")
    AppointmentResponse toResponse(Appointment entity);

    Appointment toEntity(AppointmentRequest dto);

    void update(@MappingTarget Appointment entity,
                AppointmentRequest dto);

    default AppointmentLookupResponse getLookup(Appointment appointment) {
        return AppointmentLookupResponse
                .builder()
                .id(appointment.getId())
                .date(appointment.getAppointmentDate())
                .build();
    }

}