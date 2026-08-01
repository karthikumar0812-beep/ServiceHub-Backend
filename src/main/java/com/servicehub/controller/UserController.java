package com.servicehub.controller;

import com.servicehub.dto.UpdateLocationRequest;
import com.servicehub.dto.UserProfileResponse;
import com.servicehub.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PutMapping("/location")
    public ResponseEntity<String> updateLocation(
            Authentication authentication,
            @Valid @RequestBody UpdateLocationRequest request) {

        String email = authentication.getName();

        userService.updateLocation(email, request);

        return ResponseEntity.ok("Location updated successfully");
    }


    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getProfile(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                userService.getProfile(email)
        );
    }
}