package com.servicehub.dto;

import com.servicehub.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileResponse {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private String location;

    private Role role;

    private Boolean enabled;

    private LocalDateTime createdAt;
}