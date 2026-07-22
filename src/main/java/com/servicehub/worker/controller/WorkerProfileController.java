package com.servicehub.worker.controller;

import com.servicehub.worker.dto.UpdateWorkerProfileRequest;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.service.WorkerProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/worker/profile")
@RequiredArgsConstructor
public class WorkerProfileController {

    private final WorkerProfileService workerProfileService;

    // Create or Update Worker Profile
    @PutMapping
    public ResponseEntity<WorkerProfile> updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UpdateWorkerProfileRequest request) {

        WorkerProfile profile = workerProfileService.updateProfile(
                userDetails.getUsername(),
                request
        );

        return ResponseEntity.ok(profile);
    }

    // Get Logged-in Worker's Profile
    @GetMapping
    public ResponseEntity<WorkerProfile> getProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        WorkerProfile profile = workerProfileService.getProfile(
                userDetails.getUsername()
        );

        return ResponseEntity.ok(profile);
    }
}