package com.servicehub.worker.repository;

import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.entity.WorkerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkerProfileRepository extends JpaRepository<WorkerProfile, Long> {

    Optional<WorkerProfile> findByWorker(Worker worker);

}