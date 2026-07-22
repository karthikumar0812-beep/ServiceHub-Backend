package com.servicehub.worker.service;

import com.servicehub.security.JwtService;
import com.servicehub.worker.dto.LoginWorkerRequest;
import com.servicehub.worker.dto.LoginWorkerResponse;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginWorkerService {

    private final WorkerRepository workerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginWorkerResponse login(LoginWorkerRequest request) {

        // Step 1: Find worker by email
        Worker worker = workerRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password"));

        // Step 2: Verify password
        if (!passwordEncoder.matches(
                request.getPassword(),
                worker.getPassword())) {

            throw new RuntimeException("Invalid email or password");
        }

        // Step 3: Generate JWT token
        String token = jwtService.generateToken(worker.getEmail());

        // Step 4: Return response
        return new LoginWorkerResponse(
                token,
                "Login Successful"
        );
    }
}