package com.example.eventticketing.repository;

import jakarta.enterprise.context.ApplicationScoped;
import com.example.eventticketing.model.Event;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

@ApplicationScoped
public class EventRepository implements PanacheRepository<Event> {
    // add custom queries if needed
}
