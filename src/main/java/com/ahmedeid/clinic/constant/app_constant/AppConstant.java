package com.ahmedeid.clinic.constant.app_constant;

import java.util.List;

import static java.util.List.of;

public final class AppConstant {

    private AppConstant() {
    }

    // for jwt service ...
    public static final String USER_ID = "userId";
    public static final String ROLE = "role";
    public static final String FULL_NAME = "fullName";
    public static final String SECURITY_REQUIREMENT = "Bearer Authentication";

    // for jwt filter ...
    public static final String FILTER_ROLE = "ROLE_";
    public static final String FILTER_AUTHENTICATION = "Authorization";
    public static final String FILTER_AUTHENTICATION_BEARER = "Bearer ";

    // for security config url permit
    public static final List<String> URL_PERMIT = of("/api/auth/**",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger-ui.html");

    // for JPA
    public static final String DESC = "desc";

    // cors config
    public static final List<String> CORS_ORIGIN_URLS = of("http://localhost:4200");
    public static final List<String> CORS_METHOD = of("GET", "POST", "PUT", "PATCH", "DELETE");
    public static final List<String> EXPOSE_HEADERS = of(
            "Access-Control-Allow-Headers",
            "Authorization",
            "x-xsrf-token",
            "Access-Control-Allow-Headers",
            "Origin",
            "Accept",
            "X-Requested-With",
            "Content-Type",
            "Content-Disposition",
            "Access-Control-Request-Method",
            "Access-Control-Request-Headers");

}