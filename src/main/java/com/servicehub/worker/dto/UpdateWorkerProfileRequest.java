package com.servicehub.worker.dto;

import com.servicehub.worker.enums.Profession;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Set;

@Data
public class UpdateWorkerProfileRequest {

    @NotNull
    private Set<Profession> professions;

    @NotNull
    @Min(0)
    private Integer experience;

    private String description;

    @NotNull
    @Min(1)
    private Double hourlyRate;

    @NotNull
    @Min(1)
    private Integer serviceRadius;

    @NotNull
    private Boolean available;
}