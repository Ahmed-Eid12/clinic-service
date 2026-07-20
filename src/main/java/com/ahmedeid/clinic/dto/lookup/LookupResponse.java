package com.ahmedeid.clinic.dto.lookup;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LookupResponse {
    private Long id;
    private String name;
}