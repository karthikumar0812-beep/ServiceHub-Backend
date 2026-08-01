package com.servicehub.rating.entity;

import com.servicehub.entity.User;
import com.servicehub.booking.entity.Booking;
import com.servicehub.worker.entity.WorkerProfile;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ratings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rating {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // Worker who received the rating
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_profile_id", nullable = false)
    private WorkerProfile workerProfile;


    // Customer who gave rating
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;


    // The completed booking
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false, unique = true)
    private Booking booking;


    @Column(nullable = false)
    private Integer rating;


    @Column(length = 500)
    private String review;


    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

}