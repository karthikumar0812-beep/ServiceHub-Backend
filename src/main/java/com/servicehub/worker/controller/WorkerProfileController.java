package com.servicehub.worker.controller;

import com.servicehub.worker.dto.ServiceProfileResponse;
import com.servicehub.worker.dto.UpdateWorkerProfileRequest;
import com.servicehub.worker.dto.WorkerProfileResponse;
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
@RequestMapping("/api/worker")
@RequiredArgsConstructor
public class WorkerProfileController {

    private final WorkerProfileService workerProfileService;

    // Create or Update Worker Profile
    @PutMapping("/edit-service-profile")
    public ResponseEntity<ServiceProfileResponse> updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UpdateWorkerProfileRequest request) {

        ServiceProfileResponse profile = workerProfileService.updateProfile(
                userDetails.getUsername(),
                request
        );

        return ResponseEntity.ok(profile);
    }

    // Get Logged-in Worker's Profile
    @GetMapping("/serviceprofile")
    public ResponseEntity<ServiceProfileResponse> getServiceProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        ServiceProfileResponse profile = workerProfileService.getServiceProfile(
                userDetails.getUsername()
        );

        return ResponseEntity.ok(profile);
    }

    // Get Logged-in Worker's Personal Profile
    @GetMapping("/profile")
    public ResponseEntity<WorkerProfileResponse> getWorkerProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        WorkerProfileResponse profile =
                workerProfileService.getWorkerProfile(
                        userDetails.getUsername()
                );

        return ResponseEntity.ok(profile);
    }


}