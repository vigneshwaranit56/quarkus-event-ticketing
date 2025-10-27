package com.example.eventticketing.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class Ticket extends PanacheEntity {
    public String buyerName;

    @ManyToOne
    public Event event;
}
