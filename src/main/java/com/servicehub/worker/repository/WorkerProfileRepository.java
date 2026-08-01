package com.servicehub.worker.repository;

import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.enums.Profession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface WorkerProfileRepository extends JpaRepository<WorkerProfile, Long> {

    Optional<WorkerProfile> findByWorker(Worker worker);

    /**
     * Home Page - Recommended workers based on user's location
     */
    @Query("""
            SELECT wp
            FROM WorkerProfile wp
            WHERE wp.worker.location = :location
            """)
    List<WorkerProfile> findRecommendedWorkers(
            @Param("location") String location
    );

    /**
     * Search workers by profession in user's location
     */
    @Query("""
            SELECT wp
            FROM WorkerProfile wp
            WHERE wp.worker.location = :location
            AND :profession MEMBER OF wp.professions
            """)
    List<WorkerProfile> searchByProfessionAndLocation(
            @Param("location") String location,
            @Param("profession") Profession profession
    );
    Optional<WorkerProfile> findByWorkerId(Long workerId);

    Optional<WorkerProfile> findByWorkerEmail(String email);
}