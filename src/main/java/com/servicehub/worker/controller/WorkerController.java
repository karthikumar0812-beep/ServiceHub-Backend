package com.servicehub.worker.controller;

import com.servicehub.booking.dto.BookingResponse;
import com.servicehub.worker.dto.VerifyOtpRequest;
import com.servicehub.booking.enums.BookingStatus;
import com.servicehub.worker.dto.UpdateBookingStatusRequest;
import com.servicehub.worker.service.WorkerService;
import com.servicehub.security.JwtService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("api/worker")
@RequiredArgsConstructor
public class WorkerController {


    private final WorkerService workerService;

    private final JwtService jwtService;



    @GetMapping("/my-services")
    public ResponseEntity<List<BookingResponse>> getMyServices(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam(required = false) BookingStatus status,
            @RequestParam(required = false) LocalDate serviceDate) {


        String token = authHeader.substring(7);

        String email = jwtService.extractEmail(token);


        return ResponseEntity.ok(
                workerService.getMyServices(
                        email,
                        status,
                        serviceDate
                )
        );
    }





    @PatchMapping("/bookings/{bookingId}/status")
    public ResponseEntity<BookingResponse> updateBookingStatus(

            @PathVariable Long bookingId,

            @RequestHeader("Authorization") String authHeader,

            @RequestBody UpdateBookingStatusRequest request

    ) {


        if(authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            throw new RuntimeException(
                    "Missing or invalid Authorization header"
            );
        }



        String token = authHeader.substring(7);


        String email =
                jwtService.extractEmail(token);



        BookingResponse response =
                workerService.updateBookingStatus(
                        email,
                        bookingId,
                        request.getStatus()
                );


        return ResponseEntity.ok(response);

    }





    // Verify OTP and complete service
    @PostMapping("/bookings/{bookingId}/verify-otp")
    public ResponseEntity<BookingResponse> verifyServiceOtp(

            @PathVariable Long bookingId,

            @RequestHeader("Authorization") String authHeader,

            @Valid @RequestBody VerifyOtpRequest request

    ) {


        if(authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            throw new RuntimeException(
                    "Missing or invalid Authorization header"
            );
        }



        String token = authHeader.substring(7);


        String email =
                jwtService.extractEmail(token);



        BookingResponse response =
                workerService.verifyServiceOtp(
                        email,
                        bookingId,
                        request.getOtp()
                );



        return ResponseEntity.ok(response);

    }


}