package com.ahmedeid.clinic.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.*;

@Configuration
public class CorsOriginConfiguration implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedMethods(CORS_METHOD.toArray(String[]::new))
                .allowedHeaders("*")
                .allowedOrigins(CORS_ORIGIN_URLS.toArray(String[]::new))
                .exposedHeaders(EXPOSE_HEADERS.toArray(String[]::new))
                .allowCredentials(false)
                .maxAge(-1);
    }
}
