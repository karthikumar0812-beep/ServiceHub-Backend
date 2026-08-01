package com.servicehub.rating.controller;


import com.servicehub.entity.User;
import com.servicehub.rating.dto.CreateRatingRequest;
import com.servicehub.rating.dto.RatingResponse;
import com.servicehub.rating.service.RatingService;
import com.servicehub.repository.UserRepository;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {


    private final RatingService ratingService;

    private final UserRepository userRepository;



    @PostMapping
    public ResponseEntity<RatingResponse> createRating(
            Authentication authentication,
            @Valid @RequestBody CreateRatingRequest request
    ){


        String email = authentication.getName();



        User customer =
                userRepository.findByEmail(email)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );

        RatingResponse response =
                ratingService.createRating(
                        request,
                        customer
                );

        return ResponseEntity.ok(response);

    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<RatingResponse>> getWorkerReviews(
            Authentication authentication,
            @PathVariable Long workerId) {

        String email = authentication.getName();

        // Verify the logged-in user exists
        userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        List<RatingResponse> reviews =
                ratingService.getWorkerReviews(workerId);

        return ResponseEntity.ok(reviews);
    }

}