package com.ahmedeid.clinic.service.patient;

import com.ahmedeid.clinic.dto.page.response.PageResponse;
import com.ahmedeid.clinic.dto.patient.request.PatientRequest;
import com.ahmedeid.clinic.dto.patient.response.PatientResponse;
import com.ahmedeid.clinic.entities.patient.Patient;
import com.ahmedeid.clinic.mapper.patient.PatientMapper;
import com.ahmedeid.clinic.respository.patient.PatientRepository;
import com.ahmedeid.clinic.specification.patient.PatientSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.DESC;
import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.PATIENT_NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;
    private final PatientMapper mapper;
    private final PatientSpecification patientSpecification;

    @Override
    public PatientResponse create(PatientRequest request) {
        log.info("create patient");

        Patient patient = mapper.toEntity(request);

        patient.setCreatedAt(LocalDateTime.now(ZoneId.systemDefault()));
        repository.save(patient);

        return mapper.toResponse(patient);
    }

    @Override
    public PatientResponse update(Long id,
                                  PatientRequest request) {
        log.info("update patient");

        Patient patient = repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(PATIENT_NOT_FOUND));

        mapper.update(patient, request);
        repository.save(patient);
        return mapper.toResponse(patient);

    }

    @Override
    @Transactional(readOnly = true)
    public PatientResponse findById(Long id) {

        Patient patient = repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(PATIENT_NOT_FOUND));
        return mapper.toResponse(patient);
    }

    @Override
    public void delete(Long id) {
        log.info("delete patient");

        Patient patient = repository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(PATIENT_NOT_FOUND));
        patient.setDeleted(true);

        repository.save(patient);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<PatientResponse> search(
            String keyword, int page, int size, String sortBy, String direction) {
        log.info("search patient");

        Sort sort = direction.equalsIgnoreCase(DESC)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Patient> patients = repository.findAll(
                patientSpecification.search(keyword),
                pageable);
        return PageResponse.<PatientResponse>builder()
                .content(
                        patients.stream()
                                .map(mapper::toResponse)
                                .toList()
                )
                .page(page)
                .size(size)
                .totalElements(patients.getTotalElements())
                .totalPages(patients.getTotalPages())
                .first(patients.isFirst())
                .last(patients.isLast())
                .build();

    }

}