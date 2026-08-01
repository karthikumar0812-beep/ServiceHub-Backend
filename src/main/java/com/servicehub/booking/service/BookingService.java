package com.servicehub.booking.service;

import com.servicehub.booking.dto.BookingResponse;
import com.servicehub.booking.dto.CreateBookingRequest;
import com.servicehub.booking.entity.Booking;
import com.servicehub.booking.enums.BookingStatus;
import com.servicehub.booking.repository.BookingRepository;
import com.servicehub.entity.User;
import com.servicehub.rating.repository.RatingRepository;
import com.servicehub.repository.UserRepository;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.repository.WorkerProfileRepository;
import com.servicehub.worker.repository.WorkerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final WorkerRepository workerRepository;
    private final WorkerProfileRepository workerProfileRepository;
    private final RatingRepository ratingRepository;

    private BookingResponse mapToBookingResponse(Booking booking) {

        return BookingResponse.builder()

                // Customer
                .bookingId(booking.getId())
                .customerId(booking.getUser().getId())
                .customerName(booking.getUser().getName())
                .customerPhone(booking.getUser().getPhone())

                // Worker
                .workerId(booking.getWorker().getId())
                .workerName(booking.getWorker().getName())
                .workerPhone(booking.getWorker().getPhone())

                // Booking
                .hourlyRate(booking.getBookedHourlyRate())
                .serviceDate(booking.getServiceDate())
                .address(booking.getAddress())
                .description(booking.getDescription())

                // Status
                .status(booking.getStatus())
                .createdAt(booking.getCreatedAt())
                .rated(
                        ratingRepository
                                .findByBooking(booking)
                                .isPresent()
                )

                // OTP shown only after confirmation
                .serviceOtp(
                        booking.getStatus() == BookingStatus.CONFIRMED
                                ? booking.getServiceOtp()
                                : null
                )

                .build();
    }

    public BookingResponse createBooking(String email,
                                         CreateBookingRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Worker worker = workerRepository.findById(request.getWorkerId())
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        WorkerProfile workerProfile = workerProfileRepository.findByWorker(worker)
                .orElseThrow(() -> new RuntimeException("Worker profile not found"));

        Booking booking = Booking.builder()
                .user(user)
                .worker(worker)

                .bookedHourlyRate(workerProfile.getHourlyRate())

                // Initial total amount = booked hourly rate
                .totalAmount(workerProfile.getHourlyRate())

                .serviceDate(request.getServiceDate())
                .address(request.getAddress())
                .description(request.getDescription())

                // OTP will be generated only after worker confirms
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        return mapToBookingResponse(savedBooking);
    }

    public List<BookingResponse> getUserBookings(String email,
                                                 BookingStatus status) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Booking> bookings = bookingRepository
                .findByUserAndStatusOrderByCreatedAtDesc(user, status);

        return bookings.stream()
                .map(this::mapToBookingResponse)
                .toList();
    }
}