package com.ahmedeid.clinic.dto.lookup;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentLookupResponse {

    private Long id;
    private LocalDate date;
}