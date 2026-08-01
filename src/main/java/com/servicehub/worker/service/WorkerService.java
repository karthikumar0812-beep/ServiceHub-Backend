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
import java.util.Random;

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


                        // Customer
                        .customerId(b.getUser().getId())
                        .customerName(b.getUser().getName())
                        .customerPhone(b.getUser().getPhone())


                        // Worker
                        .workerId(b.getWorker().getId())
                        .workerName(b.getWorker().getName())


                        // Booking
                        .hourlyRate(b.getBookedHourlyRate())
                        .serviceDate(b.getServiceDate())
                        .address(b.getAddress())
                        .description(b.getDescription())


                        .status(b.getStatus())
                        .createdAt(b.getCreatedAt())


                        // OTP only for confirmed bookings
                        .serviceOtp(
                                b.getStatus() == BookingStatus.CONFIRMED
                                        ? b.getServiceOtp()
                                        : null
                        )


                        .build())

                .toList();
    }




    public BookingResponse updateBookingStatus(
            String email,
            Long bookingId,
            BookingStatus status) {


        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Worker not found"));



        Booking booking = bookingRepository.findByIdAndWorker_Id(
                        bookingId,
                        worker.getId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));



        if (booking.getStatus() != BookingStatus.PENDING) {

            throw new RuntimeException(
                    "Booking has already been processed."
            );

        }



        if (status != BookingStatus.CONFIRMED &&
                status != BookingStatus.REJECTED) {

            throw new RuntimeException(
                    "Invalid booking status."
            );

        }



        booking.setStatus(status);



        // Generate OTP when worker accepts booking
        if(status == BookingStatus.CONFIRMED){


            String otp = String.valueOf(
                    100000 + new Random().nextInt(900000)
            );


            booking.setServiceOtp(otp);

            booking.setOtpVerified(false);

        }



        bookingRepository.save(booking);



        return BookingResponse.builder()

                .bookingId(booking.getId())


                // Customer
                .customerId(booking.getUser().getId())
                .customerName(booking.getUser().getName())
                .customerPhone(booking.getUser().getPhone())


                // Worker
                .workerId(booking.getWorker().getId())
                .workerName(booking.getWorker().getName())


                // Booking
                .hourlyRate(booking.getBookedHourlyRate())
                .serviceDate(booking.getServiceDate())
                .address(booking.getAddress())
                .description(booking.getDescription())


                .status(booking.getStatus())
                .createdAt(booking.getCreatedAt())


                // IMPORTANT FIX
                .serviceOtp(
                        booking.getStatus() == BookingStatus.CONFIRMED
                                ? booking.getServiceOtp()
                                : null
                )


                .build();

    }



    public BookingResponse verifyServiceOtp(
            String email,
            Long bookingId,
            String otp) {

        Worker worker = workerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Worker not found"));

        Booking booking = bookingRepository.findByIdAndWorker_Id(
                bookingId,
                worker.getId()
        ).orElseThrow(() -> new RuntimeException("Booking not found"));

        // Booking must be confirmed
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new RuntimeException("Service is not confirmed");
        }

        // Prevent OTP reuse
        if (Boolean.TRUE.equals(booking.getOtpVerified())) {
            throw new RuntimeException("OTP has already been verified");
        }

        // OTP should exist
        if (booking.getServiceOtp() == null) {
            throw new RuntimeException("OTP is no longer available");
        }

        // Verify OTP
        if (!booking.getServiceOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        // Mark booking as completed
        booking.setOtpVerified(true);
        booking.setStatus(BookingStatus.COMPLETED);

        // Clear OTP after successful verification
        booking.setServiceOtp(null);

        // Credit worker earnings
        worker.setEarnings(
                worker.getEarnings() + booking.getBookedHourlyRate()
        );

        // Increase completed services
        worker.setTotalServicesCompleted(
                worker.getTotalServicesCompleted() + 1
        );

        // Save both entities
        workerRepository.save(worker);
        bookingRepository.save(booking);

        return BookingResponse.builder()

                .bookingId(booking.getId())

                // Customer
                .customerId(booking.getUser().getId())
                .customerName(booking.getUser().getName())
                .customerPhone(booking.getUser().getPhone())

                // Worker
                .workerId(worker.getId())
                .workerName(worker.getName())
                .workerPhone(worker.getPhone())

                // Booking
                .hourlyRate(booking.getBookedHourlyRate())
                .serviceDate(booking.getServiceDate())
                .address(booking.getAddress())
                .description(booking.getDescription())

                // Status
                .status(booking.getStatus())
                .createdAt(booking.getCreatedAt())

                // Never expose OTP after completion
                .serviceOtp(null)

                .build();
    }

}