package com.servicehub.rating.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingResponse {


    private Long id;

    private String customerName;

    private Integer rating;

    private String review;

    private LocalDateTime createdAt;

}