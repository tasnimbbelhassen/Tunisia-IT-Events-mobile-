package com.itevents.dto;

import com.itevents.entity.Registration;

import java.time.LocalDateTime;

public class RegistrationResponse {

    private Long id;
    private Long eventId;
    private String eventTitle;
    private String city;
    private LocalDateTime eventDate;
    private LocalDateTime registeredAt;

    public RegistrationResponse(Registration registration) {

        this.id = registration.getId();
        this.eventId = registration.getEvent().getId();
        this.eventTitle = registration.getEvent().getTitle();
        this.city = registration.getEvent().getCity();
        this.eventDate = registration.getEvent().getEventDate();
        this.registeredAt = registration.getRegisteredAt();
    }

    public Long getId() { return id; }
    public Long getEventId() { return eventId; }
    public String getEventTitle() { return eventTitle; }
    public String getCity() { return city; }
    public LocalDateTime getEventDate() { return eventDate; }
    public LocalDateTime getRegisteredAt() { return registeredAt; }
}