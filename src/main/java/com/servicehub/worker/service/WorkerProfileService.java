package com.servicehub.worker.service;

import com.servicehub.worker.dto.UpdateWorkerProfileRequest;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.repository.WorkerProfileRepository;
import com.servicehub.worker.repository.WorkerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkerProfileService {

    private final WorkerRepository workerRepository;
    private final WorkerProfileRepository workerProfileRepository;

    public WorkerProfile updateProfile(String email,
                                       UpdateWorkerProfileRequest request) {

        // Get logged-in worker
        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        // Find existing profile
        WorkerProfile profile = workerProfileRepository
                .findByWorker(worker)
                .orElse(null);

        // Create profile if it doesn't exist
        if (profile == null) {

            profile = WorkerProfile.builder()
                    .worker(worker)
                    .professions(request.getProfessions())
                    .experience(request.getExperience())
                    .description(request.getDescription())
                    .hourlyRate(request.getHourlyRate())
                    .serviceRadius(request.getServiceRadius())
                    .available(request.getAvailable())
                    .build();

        } else {

            // Update existing profile
            profile.setProfessions(request.getProfessions());
            profile.setExperience(request.getExperience());
            profile.setDescription(request.getDescription());
            profile.setHourlyRate(request.getHourlyRate());
            profile.setServiceRadius(request.getServiceRadius());
            profile.setAvailable(request.getAvailable());
        }

        return workerProfileRepository.save(profile);
    }

    public WorkerProfile getProfile(String email) {

        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        return workerProfileRepository.findByWorker(worker)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }
}