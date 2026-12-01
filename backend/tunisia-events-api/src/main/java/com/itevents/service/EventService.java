package com.itevents.service;

import com.itevents.dto.EventResponse;
import com.itevents.entity.Event;
import com.itevents.entity.EventType;
import com.itevents.repository.EventRepository;
import com.itevents.dto.EventRequest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // Retrieve all events
    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(EventResponse::new)
                .toList();
    }

    // Retrieve one event by its ID
    public EventResponse getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        return new EventResponse(event);
    }

    // Search events by title
    public List<EventResponse> searchByTitle(String title) {
        return eventRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(EventResponse::new)
                .toList();
    }

    // Filter events by city
    public List<EventResponse> filterByCity(String city) {
        return eventRepository.findByCityIgnoreCase(city)
                .stream()
                .map(EventResponse::new)
                .toList();
    }

    // Filter events by type
    public List<EventResponse> filterByType(EventType type) {
        return eventRepository.findByType(type)
                .stream()
                .map(EventResponse::new)
                .toList();
    }

    // Filter events by city and type
    public List<EventResponse> filterByCityAndType(
            String city, EventType type) {

        return eventRepository.findByCityIgnoreCaseAndType(city, type)
                .stream()
                .map(EventResponse::new)
                .toList();
    }
    // Create a new event
    public EventResponse createEvent(EventRequest request) {

        Event event = new Event();

        updateEventFields(event, request);

        Event savedEvent = eventRepository.save(event);

        return new EventResponse(savedEvent);
    }

    // Update an existing event
    public EventResponse updateEvent(Long id, EventRequest request) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        updateEventFields(event, request);

        Event updatedEvent = eventRepository.save(event);

        return new EventResponse(updatedEvent);
    }

    // Delete an event
    @Transactional
    public void deleteEvent(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        eventRepository.delete(event);
    }

    // Reuse this method when creating or updating an event
    private void updateEventFields(Event event, EventRequest request) {

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setCity(request.getCity());
        event.setLocation(request.getLocation());
        event.setEventDate(request.getEventDate());
        event.setType(request.getType());
        event.setPrice(request.getPrice());
        event.setImageUrl(request.getImageUrl());
    }
}