# Changelog

All notable changes to the **ElectroMove Charging Platform** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html) and [Conventional Commits](https://www.conventionalcommits.org/).

---

## [1.0.0] - 2026-12-10

### Added
- **Shared kernel**: `Energy` value object, `Result`, `ApplicationError`, `AbstractDomainAggregateRoot`, `America/Lima` clock, JPA auditing, snake case and plural naming strategy, global exception handling, i18n (EN/ES) and OpenAPI configuration.
- **Charging stations**: `ChargingStation` aggregate with calculated `stationStatus`, optimistic locking, `GET /api/v1/charging-stations` and automatic seeding of four stations on `ApplicationReadyEvent`.
- **Charging sessions**: `ChargingSession` aggregate, `POST /api/v1/charging-sessions` and the `ChargingSessionCreatedEvent` with a synchronous, idempotent handler that reserves the energy in the same transaction.
- **Documentation**: README, OpenAPI annotations and JavaDoc.
