package com.itevents.controller;

import com.itevents.dto.EventRequest;
import com.itevents.dto.EventResponse;
import com.itevents.entity.EventType;
import com.itevents.service.EventService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // Get all events, with optional search and filters
    @GetMapping
    public ResponseEntity<List<EventResponse>> getAllEvents(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) EventType type) {

        if (title != null && !title.isBlank()) {
            return ResponseEntity.ok(eventService.searchByTitle(title));
        }

        if (city != null && !city.isBlank() && type != null) {
            return ResponseEntity.ok(
                    eventService.filterByCityAndType(city, type));
        }

        if (city != null && !city.isBlank()) {
            return ResponseEntity.ok(eventService.filterByCity(city));
        }

        if (type != null) {
            return ResponseEntity.ok(eventService.filterByType(type));
        }

        return ResponseEntity.ok(eventService.getAllEvents());
    }

    // Get event details by ID
    @GetMapping("/{id}")
    public ResponseEntity<EventResponse> getEventById(
            @PathVariable Long id) {

        return ResponseEntity.ok(eventService.getEventById(id));
    }

    // Create an event (ADMIN only)
    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody EventRequest request) {

        EventResponse response = eventService.createEvent(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Update an event (ADMIN only)
    @PutMapping("/{id}")
    public ResponseEntity<EventResponse> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventRequest request) {

        return ResponseEntity.ok(
                eventService.updateEvent(id, request));
    }

    // Delete an event (ADMIN only)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(
            @PathVariable Long id) {

        eventService.deleteEvent(id);

        return ResponseEntity.noContent().build();
    }
}