# Event Ticketing - Quarkus (Sample)

This is a minimal Quarkus project skeleton for an Event Ticketing system (demo).
It includes:
- Event and Ticket JPA entities (Panache)
- REST endpoints to create/list events and book tickets
- H2 in-memory database for quick testing

## Requirements
- Java 17+ (Maven will use the Java version set by your environment)
- Maven

## Run in dev mode
```bash
mvn quarkus:dev
```

Endpoints:
- `GET  /api/events` - list events
- `POST /api/events` - create event (JSON)
- `GET  /api/events/{id}` - get event
- `POST /api/events/{id}/book` - book a ticket for event id (JSON `{ "buyerName": "Alice" }`)
- `GET  /api/tickets` - list all tickets

This is a sample to get you started. Extend with authentication, payment, seat selection, UI, etc.
