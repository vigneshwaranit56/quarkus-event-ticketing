package com.example.eventticketing.repository;

import jakarta.enterprise.context.ApplicationScoped;
import com.example.eventticketing.model.Ticket;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

@ApplicationScoped
public class TicketRepository implements PanacheRepository<Ticket> {
}
