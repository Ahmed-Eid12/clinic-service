package com.ahmedeid.clinic.service.lookup;

import com.ahmedeid.clinic.dto.lookup.AppointmentLookupResponse;
import com.ahmedeid.clinic.dto.lookup.InvoiceLookupResponse;
import com.ahmedeid.clinic.dto.lookup.LookupResponse;
import com.ahmedeid.clinic.mapper.appointment.AppointmentMapper;
import com.ahmedeid.clinic.mapper.invoice.InvoiceMapper;
import com.ahmedeid.clinic.mapper.patient.PatientMapper;
import com.ahmedeid.clinic.mapper.user.UserMapper;
import com.ahmedeid.clinic.respository.appointment.AppointmentRepository;
import com.ahmedeid.clinic.respository.invoice.InvoiceRepository;
import com.ahmedeid.clinic.respository.patient.PatientRepository;
import com.ahmedeid.clinic.respository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LookupServiceImpl implements LookupService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final PatientMapper patientMapper;
    private final UserMapper userMapper;
    private final AppointmentMapper appointmentMapper;
    private final InvoiceRepository invoiceRepository;
    private final InvoiceMapper invoiceMapper;

    @Override
    public List<LookupResponse> getUsers() {
        log.info("users lookup");
        return userRepository.findAll()
                .stream().map(userMapper::getLookup).toList();
    }

    @Override
    public List<LookupResponse> getPatients() {
        log.info("patient lookup");
        return patientRepository.findAll()
                .stream().map(patientMapper::getLookup).toList();
    }

    @Override
    public List<AppointmentLookupResponse> getUnpaidInvoiceAppointmentsByPatient(Long patientId) {
        log.info("patient unpaid appointment");
        return appointmentRepository.findAppointmentsByPatientId(patientId)
                .stream().map(appointmentMapper::getLookup).toList();
    }

    @Override
    public List<InvoiceLookupResponse> getUnpaidInvoiceByPatient(Long patientId) {
        log.info("invoices for patient unpaid");
        return invoiceRepository.findByPatientAndNotPaid(patientId)
                .stream().map(invoiceMapper::getLookup).toList();
    }

}
