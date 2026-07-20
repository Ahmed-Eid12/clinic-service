package com.ahmedeid.clinic.dto.user.response;

import com.ahmedeid.clinic.dto.role.response.RoleResponse;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {

    private Long id;
    private String username;
    private String fullName;
    private String email;
    private Boolean enabled;
    private RoleResponse role;

}