package com.servicehub.worker.service;

import com.servicehub.booking.dto.BookingResponse;
import com.servicehub.booking.entity.Booking;
import com.servicehub.booking.enums.BookingStatus;
import com.servicehub.booking.repository.BookingRepository;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkerService {

    private final BookingRepository bookingRepository;
    private final WorkerRepository workerRepository;

    public List<BookingResponse> getMyServices(
            String email,
            BookingStatus status,
            LocalDate serviceDate) {

        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        List<Booking> bookings;

        if (status != null && serviceDate != null) {
            bookings = bookingRepository.findByWorker_IdAndStatusAndServiceDate(
                    worker.getId(),
                    status,
                    serviceDate
            );

        } else if (status != null) {
            bookings = bookingRepository.findByWorker_IdAndStatus(
                    worker.getId(),
                    status
            );

        } else if (serviceDate != null) {
            bookings = bookingRepository.findByWorker_IdAndServiceDate(
                    worker.getId(),
                    serviceDate
            );

        } else {
            bookings = bookingRepository.findByWorker_Id(worker.getId());
        }

        return bookings.stream()
                .map(b -> BookingResponse.builder()
                        .bookingId(b.getId())
                        .customerId(b.getUser().getId())
                        .customerName(b.getUser().getName())
                        .workerId(b.getWorker().getId())
                        .workerName(b.getWorker().getName())
                        .hourlyRate(b.getBookedHourlyRate())
                        .serviceDate(b.getServiceDate())
                        .address(b.getAddress())
                        .description(b.getDescription())
                        .status(b.getStatus())
                        .createdAt(b.getCreatedAt())
                        .build())
                .toList();
    }

    public BookingResponse updateBookingStatus(
            String email,
            Long bookingId,
            BookingStatus status) {

        // Find logged-in worker
        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        // Find booking belonging to this worker
        Booking booking = bookingRepository.findByIdAndWorker_Id(
                        bookingId,
                        worker.getId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Allow update only if booking is still pending
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking has already been processed.");
        }

        // Only allow CONFIRMED or REJECTED
        if (status != BookingStatus.CONFIRMED &&
                status != BookingStatus.REJECTED) {

            throw new RuntimeException("Invalid booking status.");
        }

        // Update status
        booking.setStatus(status);

        // Save
        bookingRepository.save(booking);

        // Return response
        return BookingResponse.builder()
                .bookingId(booking.getId())
                .customerId(booking.getUser().getId())
                .customerName(booking.getUser().getName())
                .workerId(booking.getWorker().getId())
                .workerName(booking.getWorker().getName())
                .hourlyRate(booking.getBookedHourlyRate())
                .serviceDate(booking.getServiceDate())
                .address(booking.getAddress())
                .description(booking.getDescription())
                .status(booking.getStatus())
                .createdAt(booking.getCreatedAt())
                .build();
    }
}