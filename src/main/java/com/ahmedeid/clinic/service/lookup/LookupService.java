package com.ahmedeid.clinic.service.lookup;

import com.ahmedeid.clinic.dto.lookup.AppointmentLookupResponse;
import com.ahmedeid.clinic.dto.lookup.InvoiceLookupResponse;
import com.ahmedeid.clinic.dto.lookup.LookupResponse;

import java.util.List;

public interface LookupService {

    List<LookupResponse> getUsers();

    List<LookupResponse> getPatients();

    List<AppointmentLookupResponse> getUnpaidInvoiceAppointmentsByPatient(Long patientId);

    List<InvoiceLookupResponse> getUnpaidInvoiceByPatient(Long patientId);
}