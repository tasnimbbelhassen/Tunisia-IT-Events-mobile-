
package com.itevents.repository;

import com.itevents.entity.Event;
import com.itevents.entity.EventType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByTitleContainingIgnoreCase(String title);

    List<Event> findByCityIgnoreCase(String city);

    List<Event> findByType(EventType type);

    List<Event> findByCityIgnoreCaseAndType(String city, EventType type);
}
