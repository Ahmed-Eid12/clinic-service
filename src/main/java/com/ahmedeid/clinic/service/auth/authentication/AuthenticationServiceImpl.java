package com.ahmedeid.clinic.service.auth.authentication;

import com.ahmedeid.clinic.dto.auth.request.LoginRequest;
import com.ahmedeid.clinic.dto.auth.request.RefreshTokenRequest;
import com.ahmedeid.clinic.dto.auth.response.LoginResponse;
import com.ahmedeid.clinic.dto.auth.response.RefreshTokenResponse;
import com.ahmedeid.clinic.entities.user.User;
import com.ahmedeid.clinic.exception.AppManagementException;
import com.ahmedeid.clinic.respository.user.UserRepository;
import com.ahmedeid.clinic.service.auth.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.INVALID_USERNAME_PASSWORD;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Override
    public LoginResponse login(LoginRequest request) {
        log.info("authenticate user with username and password");
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );
        } catch (Exception e) {
            throw new AppManagementException(INVALID_USERNAME_PASSWORD);
        }

        User user = userRepository.findByUsernameIgnoreCase(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException(INVALID_USERNAME_PASSWORD));

        String accessToken = jwtService.generateAccessToken(user);

        String refreshTokenValue = jwtService.generateRefreshToken(user);

        return LoginResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .role(user.getRole().getName())
                .accessToken(accessToken)
                .refreshToken(refreshTokenValue)
                .build();
    }

    @Override
    public RefreshTokenResponse refreshToken(RefreshTokenRequest request) {
        log.info("refresh user token");
        Long userId = jwtService.extractUserId(request.getRefreshToken());
        User user = userRepository.getReferenceById(userId);
        String accessToken = jwtService.generateAccessToken(user);
        String newRefreshToken = jwtService.generateRefreshToken(user);

        return RefreshTokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(newRefreshToken)
                .build();
    }

}