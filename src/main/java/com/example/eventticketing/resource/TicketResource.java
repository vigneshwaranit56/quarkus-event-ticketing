package com.example.eventticketing.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.example.eventticketing.model.Ticket;
import com.example.eventticketing.repository.TicketRepository;

import java.util.List;

@Path("/api/tickets")
@Produces(MediaType.APPLICATION_JSON)
public class TicketResource {

    @Inject
    TicketRepository ticketRepo;

    @GET
    public List<Ticket> list() {
        return ticketRepo.listAll();
    }
}
