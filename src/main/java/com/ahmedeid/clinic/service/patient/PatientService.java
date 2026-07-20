package com.ahmedeid.clinic.service.patient;

import com.ahmedeid.clinic.dto.page.response.PageResponse;
import com.ahmedeid.clinic.dto.patient.request.PatientRequest;
import com.ahmedeid.clinic.dto.patient.response.PatientResponse;

public interface PatientService {

    PatientResponse create(PatientRequest request);

    PatientResponse update(Long id, PatientRequest request);

    PatientResponse findById(Long id);

    void delete(Long id);

    PageResponse<PatientResponse> search(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction);

}