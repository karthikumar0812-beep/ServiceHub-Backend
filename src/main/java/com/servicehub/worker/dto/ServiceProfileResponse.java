package com.servicehub.worker.dto;

import com.servicehub.worker.enums.Profession;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class ServiceProfileResponse {

    private boolean profileCompleted;

    private Long id;

    private Long workerId;

    private String workerName;

    private String email;

    private Set<Profession> professions;

    private Integer experience;

    private String description;

    private Double hourlyRate;

    private Integer serviceRadius;

    private boolean available;
}