package com.servicehub.home.dto;

import com.servicehub.worker.enums.Profession;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class HomeServiceResponse {

    private Long workerId;

    private String workerName;

    private Set<Profession> professions;

    private Integer experience;

    private Double hourlyRate;

    private Double averageRating;

    private Integer totalReviews;

    private Boolean available;
}