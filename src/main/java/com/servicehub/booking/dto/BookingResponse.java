package com.servicehub.booking.dto;

import com.servicehub.booking.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class BookingResponse {

    private Long bookingId;


    // Customer Details
    private Long customerId;
    private String customerName;
    private String customerPhone;


    // Worker Details
    private Long workerId;
    private String workerName;
    private String workerPhone;


    // Booking Details
    private Double hourlyRate;
    private LocalDate serviceDate;
    private String address;
    private String description;


    // Status
    private BookingStatus status;


    // Created Time
    private LocalDateTime createdAt;

    private String serviceOtp;

    private Boolean rated;
}