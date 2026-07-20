package com.ahmedeid.clinic.dto.dashboard.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class DashboardResponse {

    private Long totalPatients;
    private Long todayAppointments;
    private Long unpaidInvoices;
    private BigDecimal totalRevenue;

}