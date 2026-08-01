package com.servicehub.worker.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "workers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // Basic Information
    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String phone;

    @Column(nullable = false)
    private String location;


    @Builder.Default
    @Column(nullable = false)
    private Boolean verified = false;


    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;


    @Column(nullable = false)
    private LocalDateTime updatedAt;


    @Builder.Default
    @Column(nullable = false)
    private Double earnings = 0.0;


    @Builder.Default
    @Column(nullable = false)
    private Integer totalServicesCompleted = 0;



    // Worker profile details
    @OneToOne(
            mappedBy = "worker",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private WorkerProfile profile;



    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }


    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}