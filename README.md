# ElectroMove Charging Platform

## Overview

ElectroMove Charging Platform is a RESTful API that supports **ElectroMove**, a company that operates a network of
charging stations backed by storage batteries. Each station has a single connector. This first version lets clients
**query the charging stations** and **register charging sessions** that reserve energy on a station. The platform
reserves energy and occupies the connector; it does not start a physical recharge.

## Authorship

- **Author:** Palacin Lazo Gerardo Valentin
- **Student code:** u20211c201
- **NRC:** 16692
- **Repository:** https://github.com/GerardoPalacin03/eb16692u20211c201prueba2

## Architecture

The application follows **Domain-Driven Design** and a **layered architecture** (`domain`, `application`,
`infrastructure` and `interfaces`) organized in bounded contexts:

| Bounded context | Purpose |
|-----------------|---------|
| `charging` | Two independent aggregates, `ChargingStation` and `ChargingSession`, their commands, queries and the `ChargingSessionCreatedEvent` domain event with its synchronous handler. It also seeds the initial stations |
| `shared`   | Kernel reused by the other contexts: the `Energy` value object, `Result`, `ApplicationError`, `AbstractDomainAggregateRoot`, auditing, naming strategy, error handling, i18n, clock and OpenAPI configuration |


### Registering a charging session

1. The request is validated (HTTP 400), the station is searched (404) and the reservation is checked: station
   available (409), same unit (422) and enough energy (422).
2. The session is saved as `PENDING` and the `ChargingSessionCreatedEvent` is published before the transaction is committed.
3. A synchronous handler, inside the same transaction, discounts the energy and assigns the active session of the station.
   If the session was already processed, it finishes without changes.
4. The station is saved with optimistic locking (`@Version`). If another request changed the station first,
   the whole transaction is rolled back and the response is HTTP 409.

## Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/v1/charging-sessions` | Registers a charging session and reserves the requested energy. Returns `201 Created` with the session |
| GET | `/api/v1/charging-stations` | Returns all the charging stations with their calculated `stationStatus`. Returns `200 OK` |

Error responses: `400` invalid data, `404` unknown station, `409` unavailable station or concurrency conflict,
`422` different energy unit or insufficient energy. Messages are returned in English or Spanish according to the
`Accept-Language` header (`en`, `en-US`, `es`, `es-PE`). English is the default language.

## Running the application

1. Install **JDK 27** and **MySQL 8+**.
2. Optionally set `DATABASE_USER` and `DATABASE_PASSWORD` (defaults: `root` / `password`).
3. Run `Eb16692u20211c201prueba2Application`. The `electromove_charging_os` schema and the `charging_stations` and
   `charging_sessions` tables are created on startup.
4. Four stations are loaded automatically when the application is ready and the `charging_stations` table is empty.
5. Open `http://localhost:8080/swagger-ui/index.html` to explore the OpenAPI documentation.