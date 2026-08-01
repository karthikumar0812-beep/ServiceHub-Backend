package com.servicehub.booking.entity;

import com.servicehub.booking.enums.BookingStatus;
import com.servicehub.entity.User;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.enums.Profession;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Customer who booked
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Worker who receives the booking
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id", nullable = false)
    private Worker worker;


    // Price at the time of booking
    @Column(nullable = false)
    private Double bookedHourlyRate;

    // Service date selected by customer
    @Column(nullable = false)
    private LocalDate serviceDate;

    // Customer address
    @Column(nullable = false, length = 300)
    private String address;

    // Description of the work
    @Column(length = 500)
    private String description;

    // Booking status
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    // Booking creation time
    @Builder.Default
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();


    // Service OTP shared by customer
    @Column(length = 6)
    private String serviceOtp;


    // OTP verification status
    @Builder.Default
    @Column(nullable = false)
    private Boolean otpVerified = false;

    @Column(nullable = false)
    private Double totalAmount;

    private LocalDateTime completedAt;
}