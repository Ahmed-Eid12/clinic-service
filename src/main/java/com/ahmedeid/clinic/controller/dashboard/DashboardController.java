package com.ahmedeid.clinic.controller.dashboard;

import com.ahmedeid.clinic.dto.common.ApiResponse;
import com.ahmedeid.clinic.dto.dashboard.response.DashboardResponse;
import com.ahmedeid.clinic.service.dashboard.DashboardService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.SECURITY_REQUIREMENT;
import static com.ahmedeid.clinic.constant.messages.message.OtherMessage.SUCCESS;
import static com.ahmedeid.clinic.constant.routes.dashboard.DashboardRoute.BASE;
import static com.ahmedeid.clinic.constant.routes.dashboard.DashboardRoute.TAG;

@RestController
@RequestMapping(BASE)
@RequiredArgsConstructor
@Tag(name = TAG)
@SecurityRequirement(name = SECURITY_REQUIREMENT)
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<ApiResponse<DashboardResponse>> dashboard() {

        return ResponseEntity.ok(
                ApiResponse.<DashboardResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(dashboardService.dashboard())
                        .build());
    }

}