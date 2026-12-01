package com.itevents.service;

import com.itevents.dto.RegistrationResponse;
import com.itevents.entity.Event;
import com.itevents.entity.Registration;
import com.itevents.entity.User;
import com.itevents.repository.EventRepository;
import com.itevents.repository.RegistrationRepository;
import com.itevents.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public RegistrationService(
            RegistrationRepository registrationRepository,
            EventRepository eventRepository,
            UserRepository userRepository) {

        this.registrationRepository = registrationRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    // Register the connected user for an event
    @Transactional
    public RegistrationResponse registerForEvent(
            String email, Long eventId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (registrationRepository.existsByUserIdAndEventId(
                user.getId(), eventId)) {

            throw new RuntimeException(
                    "You are already registered for this event");
        }

        Registration registration = new Registration();

        registration.setUser(user);
        registration.setEvent(event);

        Registration savedRegistration =
                registrationRepository.save(registration);

        return new RegistrationResponse(savedRegistration);
    }

    // Retrieve registrations belonging to the connected user
    @Transactional(readOnly = true)
    public List<RegistrationResponse> getMyRegistrations(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return registrationRepository.findByUserId(user.getId())
                .stream()
                .map(RegistrationResponse::new)
                .toList();
    }

    // Cancel a registration
    @Transactional
    public void cancelRegistration(String email, Long eventId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Registration registration =
                registrationRepository.findByUserIdAndEventId(
                                user.getId(), eventId)
                        .orElseThrow(() ->
                                new RuntimeException("Registration not found"));

        registrationRepository.delete(registration);
    }
}