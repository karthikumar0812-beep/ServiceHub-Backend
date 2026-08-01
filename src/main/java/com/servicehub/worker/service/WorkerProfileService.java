package com.servicehub.worker.service;

import com.servicehub.worker.dto.ServiceProfileResponse;
import com.servicehub.worker.dto.UpdateWorkerProfileRequest;
import com.servicehub.worker.dto.WorkerProfileResponse;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.repository.WorkerProfileRepository;
import com.servicehub.worker.repository.WorkerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkerProfileService {

    private final WorkerRepository workerRepository;
    private final WorkerProfileRepository workerProfileRepository;

    public ServiceProfileResponse updateProfile(
            String email,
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

        WorkerProfile savedProfile = workerProfileRepository.save(profile);

        return ServiceProfileResponse.builder()
                .id(savedProfile.getId())
                .workerId(savedProfile.getWorker().getId())
                .workerName(savedProfile.getWorker().getName())
                .email(savedProfile.getWorker().getEmail())
                .professions(savedProfile.getProfessions())
                .experience(savedProfile.getExperience())
                .description(savedProfile.getDescription())
                .hourlyRate(savedProfile.getHourlyRate())
                .serviceRadius(savedProfile.getServiceRadius())
                .available(savedProfile.getAvailable())
                .build();
    }

    public ServiceProfileResponse getServiceProfile(String email) {

        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        WorkerProfile profile = workerProfileRepository
                .findByWorker(worker)
                .orElse(null);

        // Worker has not created a service profile yet
        if (profile == null) {
            return ServiceProfileResponse.builder()
                    .workerId(worker.getId())
                    .workerName(worker.getName())
                    .email(worker.getEmail())
                    .professions(Collections.emptySet())
                    .experience(0)
                    .description("")
                    .hourlyRate(0.0)
                    .serviceRadius(0)
                    .available(false)
                    .profileCompleted(false)
                    .build();
        }

        return ServiceProfileResponse.builder()
                .id(profile.getId())
                .workerId(worker.getId())
                .workerName(worker.getName())
                .email(worker.getEmail())
                .professions(profile.getProfessions())
                .experience(profile.getExperience())
                .description(profile.getDescription())
                .hourlyRate(profile.getHourlyRate())
                .serviceRadius(profile.getServiceRadius())
                .available(profile.getAvailable())
                .profileCompleted(true)
                .build();
    }

    public WorkerProfileResponse getWorkerProfile(String email) {

        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Worker not found"));

        return WorkerProfileResponse.builder()
                .id(worker.getId())
                .name(worker.getName())
                .email(worker.getEmail())
                .phone(worker.getPhone())
                .location(worker.getLocation())
                .verified(worker.getVerified())
                .earnings(worker.getEarnings())
                .totalServicesCompleted(worker.getTotalServicesCompleted())
                .averageRating(
                        worker.getProfile() != null
                                ? worker.getProfile().getAverageRating()
                                : 0.0
                )
                .build();
    }


}