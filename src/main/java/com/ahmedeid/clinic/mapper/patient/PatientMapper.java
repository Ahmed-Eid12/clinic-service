package com.ahmedeid.clinic.mapper.patient;

import com.ahmedeid.clinic.dto.lookup.LookupResponse;
import com.ahmedeid.clinic.dto.patient.request.PatientRequest;
import com.ahmedeid.clinic.dto.patient.response.PatientResponse;
import com.ahmedeid.clinic.entities.patient.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    Patient toEntity(PatientRequest dto);

    PatientResponse toResponse(Patient entity);

    void update(@MappingTarget Patient entity,
                PatientRequest dto);

    default LookupResponse getLookup(Patient entity) {
        return LookupResponse
                .builder()
                .id(entity.getId())
                .name(entity.getFirstName() + " " + entity.getLastName())
                .build();
    }

}