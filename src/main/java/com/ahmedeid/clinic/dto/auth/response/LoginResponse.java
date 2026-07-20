package com.ahmedeid.clinic.dto.auth.response;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LoginResponse {

    private Long id;
    private String username;
    private String fullName;
    private String role;
    private String accessToken;
    private String refreshToken;

}