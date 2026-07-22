package com.servicehub.worker.service;

import com.servicehub.worker.dto.RegisterWorkerRequest;
import com.servicehub.worker.dto.RegisterWorkerResponse;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterWorkerService {

    private final WorkerRepository workerRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterWorkerResponse register(RegisterWorkerRequest request) {

        // Check if email already exists
        if (workerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Check if phone number already exists
        if (workerRepository.existsByPhone(request.getPhone())) {
            throw new RuntimeException("Phone number already exists");
        }

        // Create Worker object
        Worker worker = Worker.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .location(request.getLocation())
                .build();

        // Save Worker
        Worker savedWorker = workerRepository.save(worker);

        // Return response
        return new RegisterWorkerResponse(
                savedWorker.getId(),
                "Worker registered successfully"
        );
    }
}