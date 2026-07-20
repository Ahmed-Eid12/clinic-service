package com.ahmedeid.clinic.entities.invoice;

import com.ahmedeid.clinic.constant.enums.PaymentStatus;
import com.ahmedeid.clinic.entities.appointment.Appointment;
import com.ahmedeid.clinic.entities.base.BaseEntity;
import com.ahmedeid.clinic.entities.patient.Patient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "invoices")
public class Invoice extends BaseEntity {

    @Column(nullable = false,unique = true,length = 50)
    private String invoiceNumber;

    @Column(name = "PatientId")
    private Long patientId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PatientId", nullable = false, insertable = false, updatable = false)
    private Patient patient;

    @Column(name = "AppointmentId")
    private Long appointmentId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AppointmentId", nullable = false, insertable = false, updatable = false)
    private Appointment appointment;

    private LocalDate invoiceDate;

    private BigDecimal subTotal;

    private BigDecimal vat;

    private BigDecimal discount;

    private BigDecimal vatAmount;

    private BigDecimal discountAmount;

    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @OneToMany(mappedBy = "invoice",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<InvoiceItem> items=new ArrayList<>();

}