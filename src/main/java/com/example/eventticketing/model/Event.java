package com.example.eventticketing.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;

@Entity
public class Event extends PanacheEntity {
    public String name;
    public String location;
    public String description;
    public long capacity;
    public long ticketsSold;

    public boolean isSoldOut() {
        return ticketsSold >= capacity;
    }
}
