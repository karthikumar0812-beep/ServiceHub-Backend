package com.servicehub.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateLocationRequest {

    @NotBlank(message = "Location is required")
    private String location;
}
