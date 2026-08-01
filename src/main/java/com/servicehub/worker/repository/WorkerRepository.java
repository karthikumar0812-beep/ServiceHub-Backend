package com.servicehub.worker.repository;

import com.servicehub.worker.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkerRepository extends JpaRepository<Worker, Long> {

    Optional<Worker> findByEmail(String email);

    Optional<Worker> findByPhone(String phone);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);


}