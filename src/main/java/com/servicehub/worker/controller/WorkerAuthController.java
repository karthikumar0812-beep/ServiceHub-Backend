package com.servicehub.worker.controller;

import com.servicehub.worker.dto.LoginWorkerRequest;
import com.servicehub.worker.dto.LoginWorkerResponse;
import com.servicehub.worker.dto.RegisterWorkerRequest;
import com.servicehub.worker.dto.RegisterWorkerResponse;
import com.servicehub.worker.service.LoginWorkerService;
import com.servicehub.worker.service.RegisterWorkerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/worker")
@RequiredArgsConstructor
public class WorkerAuthController {

    private final RegisterWorkerService registerWorkerService;
    private final LoginWorkerService loginWorkerService;

    @PostMapping("/register")
    public ResponseEntity<RegisterWorkerResponse> registerWorker(
            @Valid @RequestBody RegisterWorkerRequest request) {

        RegisterWorkerResponse response =
                registerWorkerService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginWorkerResponse> loginWorker(
            @Valid @RequestBody LoginWorkerRequest request) {

        LoginWorkerResponse response =
                loginWorkerService.login(request);

        return ResponseEntity.ok(response);
    }
}