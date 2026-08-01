package com.servicehub.home.service;

import com.servicehub.entity.User;
import com.servicehub.home.dto.HomeServiceResponse;
import com.servicehub.home.dto.SearchRequest;
import com.servicehub.repository.UserRepository;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.enums.Profession;
import com.servicehub.worker.repository.WorkerProfileRepository;
import com.servicehub.home.dto.WorkerDetailsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HomeService {

    private final UserRepository userRepository;
    private final WorkerProfileRepository workerProfileRepository;

    /**
     * Home Page - Recommended Workers
     */
    public List<HomeServiceResponse> getRecommendedWorkers(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<WorkerProfile> workers =
                workerProfileRepository.findRecommendedWorkers(
                        user.getLocation()
                );

        Collections.shuffle(workers);

        return workers.stream()
                .limit(10)
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Search Workers by Profession in User's Location
     */
    public List<HomeServiceResponse> searchWorkers(
            String email,
            SearchRequest request) {

        // Logged-in user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Convert keyword -> Profession
        Profession profession;

        try {
            profession = Profession.valueOf(
                    request.getKeyword()
                            .trim()
                            .toUpperCase()
            );
        } catch (IllegalArgumentException ex) {
            throw new RuntimeException(
                    "No service found for: " + request.getKeyword()
            );
        }

        // Search only in user's location
        List<WorkerProfile> workers =
                workerProfileRepository.searchByProfessionAndLocation(
                        user.getLocation(),
                        profession
                );

        return workers.stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Entity -> DTO
     */
    private HomeServiceResponse mapToResponse(WorkerProfile profile) {

        return HomeServiceResponse.builder()
                .workerId(profile.getWorker().getId())
                .workerName(profile.getWorker().getName())
                .professions(profile.getProfessions())
                .experience(profile.getExperience())
                .hourlyRate(profile.getHourlyRate())
                .averageRating(profile.getAverageRating())
                .totalReviews(profile.getTotalReviews())
                .available(profile.getAvailable())
                .build();
    }

    public WorkerDetailsResponse getWorkerDetails(Long workerId) {

        WorkerProfile profile = workerProfileRepository.findByWorkerId(workerId)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        return WorkerDetailsResponse.builder()
                // Worker Information
                .workerId(profile.getWorker().getId())
                .name(profile.getWorker().getName())
                .email(profile.getWorker().getEmail())
                .phone(profile.getWorker().getPhone())
                .location(profile.getWorker().getLocation())

                // Worker Profile
                .professions(profile.getProfessions())
                .experience(profile.getExperience())
                .description(profile.getDescription())
                .hourlyRate(profile.getHourlyRate())
                .serviceRadius(profile.getServiceRadius())

                // Statistics
                .averageRating(profile.getAverageRating())
                .totalReviews(profile.getTotalReviews())
                .totalServices(profile.getTotalServices())

                // Availability
                .available(profile.getAvailable())

                .build();
    }
}