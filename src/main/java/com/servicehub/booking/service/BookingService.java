package com.servicehub.booking.service;

import com.servicehub.booking.dto.BookingResponse;
import com.servicehub.booking.dto.CreateBookingRequest;
import com.servicehub.booking.entity.Booking;
import com.servicehub.booking.repository.BookingRepository;
import com.servicehub.entity.User;
import com.servicehub.repository.UserRepository;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.entity.WorkerProfile;
import com.servicehub.worker.repository.WorkerProfileRepository;
import com.servicehub.worker.repository.WorkerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final WorkerRepository workerRepository;
    private final WorkerProfileRepository workerProfileRepository;

    public BookingResponse createBooking(String email,
                                         CreateBookingRequest request) {

        // Logged-in customer
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Selected worker
        Worker worker = workerRepository.findById(request.getWorkerId())
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        // Worker profile
        WorkerProfile workerProfile = workerProfileRepository.findByWorker(worker)
                .orElseThrow(() -> new RuntimeException("Worker profile not found"));

        //create booking
        Booking booking = Booking.builder()
                .user(user)
                .worker(worker)
                .bookedHourlyRate(workerProfile.getHourlyRate())
                .serviceDate(request.getServiceDate())
                .address(request.getAddress())
                .description(request.getDescription())
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        return BookingResponse.builder()
                .bookingId(savedBooking.getId())

                .customerId(user.getId())
                .customerName(user.getName())

                .workerId(worker.getId())
                .workerName(worker.getName())

                .hourlyRate(savedBooking.getBookedHourlyRate())
                .serviceDate(savedBooking.getServiceDate())
                .address(savedBooking.getAddress())
                .description(savedBooking.getDescription())

                .status(savedBooking.getStatus())
                .createdAt(savedBooking.getCreatedAt())

                .build();


    }

}