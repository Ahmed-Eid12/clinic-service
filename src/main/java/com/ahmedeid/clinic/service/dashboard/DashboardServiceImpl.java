package com.ahmedeid.clinic.service.dashboard;

import com.ahmedeid.clinic.dto.dashboard.response.DashboardResponse;
import com.ahmedeid.clinic.respository.appointment.AppointmentRepository;
import com.ahmedeid.clinic.respository.invoice.InvoiceRepository;
import com.ahmedeid.clinic.respository.patient.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardServiceImpl implements DashboardService {

    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final InvoiceRepository invoiceRepository;

    @Override
    public DashboardResponse dashboard() {
        log.info("dashboard counts");
        return DashboardResponse.builder()
                .totalPatients(
                        patientRepository.totalPatients()
                )
                .todayAppointments(
                        appointmentRepository.todayAppointments(LocalDate.now(ZoneId.systemDefault()))
                )
                .totalRevenue(
                        invoiceRepository.totalRevenue()
                )
                .unpaidInvoices(
                        invoiceRepository.unpaidInvoices()
                )
                .build();
    }
}