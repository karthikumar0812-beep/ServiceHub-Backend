package com.servicehub.home.controller;

import com.servicehub.home.dto.HomeServiceResponse;
import com.servicehub.home.dto.SearchRequest;
import com.servicehub.home.service.HomeService;
import com.servicehub.home.dto.WorkerDetailsResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService homeService;

    @GetMapping("/recommended")
    public ResponseEntity<List<HomeServiceResponse>> getRecommendedWorkers(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                homeService.getRecommendedWorkers(email)
        );
    }

    @PostMapping("/search")
    public ResponseEntity<List<HomeServiceResponse>> searchWorkers(
            Authentication authentication,
            @Valid @RequestBody SearchRequest request) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                homeService.searchWorkers(email, request)
        );
    }

    @GetMapping("/workers/{workerId}")
    public ResponseEntity<WorkerDetailsResponse> getWorkerDetails(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                homeService.getWorkerDetails(workerId)
        );
    }
}