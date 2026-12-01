package com.itevents.dto;

import com.itevents.entity.Event;
import java.time.LocalDateTime;
import java.math.BigDecimal;

public class EventResponse {

    private Long id;
    private String title;
    private String description;
    private String city;
    private String location;
    private LocalDateTime eventDate;
    private String type;
    private BigDecimal price;
    private String imageUrl;

    public EventResponse(Event event) {
        this.id = event.getId();
        this.title = event.getTitle();
        this.description = event.getDescription();
        this.city = event.getCity();
        this.location = event.getLocation();
        this.eventDate = event.getEventDate();
        this.type = event.getType().name();
        this.price = event.getPrice();
        this.imageUrl = event.getImageUrl();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCity() { return city; }
    public String getLocation() { return location; }
    public LocalDateTime getEventDate() { return eventDate; }
    public String getType() { return type; }
    public BigDecimal getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }
}