package com.servicehub.worker.entity;

import com.servicehub.worker.enums.Profession;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "worker_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "worker_id", nullable = false, unique = true)
    private Worker worker;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "worker_professions",
            joinColumns = @JoinColumn(name = "worker_profile_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "profession")
    @Builder.Default
    private Set<Profession> professions = new HashSet<>();

    @Column(nullable = false)
    private Integer experience;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Double hourlyRate;

    @Column(nullable = false)
    private Integer serviceRadius;

    @Builder.Default
    @Column(nullable = false)
    private Integer totalServices = 0;

    @Builder.Default
    @Column(nullable = false)
    private Double averageRating = 0.0;

    @Builder.Default
    @Column(nullable = false)
    private Integer totalReviews = 0;

    @Builder.Default
    @Column(nullable = false)
    private Boolean available = true;
}