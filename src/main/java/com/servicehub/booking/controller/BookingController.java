package com.servicehub.booking.controller;

import com.servicehub.booking.dto.BookingResponse;
import com.servicehub.booking.dto.CreateBookingRequest;
import com.servicehub.booking.entity.Booking;
import com.servicehub.booking.enums.BookingStatus;
import com.servicehub.booking.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateBookingRequest request) {

        BookingResponse booking = bookingService.createBooking(
                userDetails.getUsername(),
                request
        );

        return ResponseEntity.ok(booking);
    }



    @GetMapping
    public ResponseEntity<List<BookingResponse>> getUserBookings(
            Authentication authentication,
            @RequestParam BookingStatus status) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                bookingService.getUserBookings(email, status)
        );
    }
}