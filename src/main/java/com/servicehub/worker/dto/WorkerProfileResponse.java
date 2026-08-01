package com.servicehub.worker.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WorkerProfileResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String location;
    private Boolean verified;
    private Double earnings;
    private Integer totalServicesCompleted;
    private Double averageRating;
}