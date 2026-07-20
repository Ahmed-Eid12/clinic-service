package com.ahmedeid.clinic.controller.authentication;

import com.ahmedeid.clinic.dto.auth.request.LoginRequest;
import com.ahmedeid.clinic.dto.auth.request.RefreshTokenRequest;
import com.ahmedeid.clinic.dto.auth.response.LoginResponse;
import com.ahmedeid.clinic.dto.auth.response.RefreshTokenResponse;
import com.ahmedeid.clinic.dto.common.ApiResponse;
import com.ahmedeid.clinic.service.auth.authentication.AuthenticationService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.SECURITY_REQUIREMENT;
import static com.ahmedeid.clinic.constant.routes.authentication.AuthenticationRoute.BASE;
import static com.ahmedeid.clinic.constant.routes.authentication.AuthenticationRoute.TAG;

@RestController
@RequestMapping(BASE)
@RequiredArgsConstructor
@Tag(name = TAG)
@SecurityRequirement(name = SECURITY_REQUIREMENT)
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response =
                authenticationService.login(request);

        return ResponseEntity.ok(
                ApiResponse.<LoginResponse>builder()
                        .success(true)
                        .message("Login successful")
                        .data(response)
                        .build()
        );

    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<RefreshTokenResponse>> refreshToken(
            @Valid @RequestBody RefreshTokenRequest request) {

        RefreshTokenResponse response =
                authenticationService.refreshToken(request);

        return ResponseEntity.ok(
                ApiResponse.<RefreshTokenResponse>builder()
                        .success(true)
                        .message("Token refreshed")
                        .data(response)
                        .build()
        );

    }

}