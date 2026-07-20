package com.ahmedeid.clinic.service.auth.authentication;

import com.ahmedeid.clinic.dto.auth.request.LoginRequest;
import com.ahmedeid.clinic.dto.auth.request.RefreshTokenRequest;
import com.ahmedeid.clinic.dto.auth.response.LoginResponse;
import com.ahmedeid.clinic.dto.auth.response.RefreshTokenResponse;

public interface AuthenticationService {

    LoginResponse login(LoginRequest request);

    RefreshTokenResponse refreshToken(RefreshTokenRequest request);
}
