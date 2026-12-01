package com.itevents.controller;

import com.itevents.dto.RegistrationResponse;
import com.itevents.service.RegistrationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(
            RegistrationService registrationService) {

        this.registrationService = registrationService;
    }

    // Get registrations of the connected user
    @GetMapping("/me")
    public ResponseEntity<List<RegistrationResponse>> getMyRegistrations(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                registrationService.getMyRegistrations(email));
    }

    // Register the connected user for an event
    @PostMapping("/{eventId}")
    public ResponseEntity<RegistrationResponse> registerForEvent(
            @PathVariable Long eventId,
            Authentication authentication) {

        String email = authentication.getName();

        RegistrationResponse response =
                registrationService.registerForEvent(email, eventId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Cancel the connected user's registration
    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> cancelRegistration(
            @PathVariable Long eventId,
            Authentication authentication) {

        String email = authentication.getName();

        registrationService.cancelRegistration(email, eventId);

        return ResponseEntity.noContent().build();
    }
}