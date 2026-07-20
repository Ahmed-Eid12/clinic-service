package com.ahmedeid.clinic.filter;

import com.ahmedeid.clinic.respository.user.UserRepository;
import com.ahmedeid.clinic.service.auth.jwt.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.FILTER_AUTHENTICATION;
import static com.ahmedeid.clinic.constant.app_constant.AppConstant.FILTER_AUTHENTICATION_BEARER;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token = getToken(request);

        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            String username = jwtService.extractUsername(token);
            if (username != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null) {

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                List.of(
                                        new SimpleGrantedAuthority(jwtService.extractRole(token)))
                        );

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            SecurityContextHolder.clearContext();
        }
        filterChain.doFilter(request, response);

    }

    private String getToken(HttpServletRequest request) {

        String header =
                request.getHeader(FILTER_AUTHENTICATION);
        if (StringUtils.hasText(header)
                && header.startsWith(FILTER_AUTHENTICATION_BEARER)) {
            return header.substring(7);
        }
        return null;

    }

}