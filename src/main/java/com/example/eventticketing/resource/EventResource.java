package com.example.eventticketing.resource;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import com.example.eventticketing.model.Event;
import com.example.eventticketing.model.Ticket;
import com.example.eventticketing.repository.EventRepository;
import com.example.eventticketing.repository.TicketRepository;

import java.net.URI;
import java.util.List;

@Path("/api/events")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EventResource {

    @Inject
    EventRepository eventRepo;

    @Inject
    TicketRepository ticketRepo;

    @GET
    public List<Event> list() {
        return eventRepo.listAll();
    }

    @POST
    @Transactional
    public Response create(Event event) {
        event.ticketsSold = 0;
        event.persist();
        return Response.created(URI.create("/api/events/" + event.id)).entity(event).build();
    }

    @GET
    @Path("{id}")
    public Event get(@PathParam("id") Long id) {
        return eventRepo.findById(id);
    }

    @POST
    @Path("{id}/book")
    @Transactional
    public Response book(@PathParam("id") Long id, BookingRequest req) {
        Event ev = eventRepo.findById(id);
        if (ev == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        if (ev.isSoldOut()) {
            return Response.status(Response.Status.CONFLICT).entity("Event sold out").build();
        }
        Ticket t = new Ticket();
        t.buyerName = req.buyerName;
        t.event = ev;
        t.persist();
        ev.ticketsSold += 1;
        ev.persist();
        return Response.created(URI.create("/api/tickets/" + t.id)).entity(t).build();
    }

    public static class BookingRequest {
        public String buyerName;
    }
}
