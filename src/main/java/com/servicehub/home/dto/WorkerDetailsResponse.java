package com.servicehub.home.dto;

import com.servicehub.worker.enums.Profession;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkerDetailsResponse {

    // Worker Information
    private Long workerId;
    private String name;
    private String email;
    private String phone;
    private String location;

    // Worker Profile
    private Set<Profession> professions;
    private Integer experience;
    private String description;
    private Double hourlyRate;
    private Integer serviceRadius;

    // Statistics
    private Double averageRating;
    private Integer totalReviews;
    private Integer totalServices;

    // Availability
    private Boolean available;
}