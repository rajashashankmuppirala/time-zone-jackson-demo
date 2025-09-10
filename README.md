# Time Zone Jackson Demo

A small Spring Boot app that returns the current date/time and timezone details.  
Per-request timezone is determined by the `x-timezone` HTTP header; if not provided or invalid, the default configured via `spring.jackson.time-zone` is used.

## Running the App

- Build and run:
  - With Maven: `./mvnw spring-boot:run`
- The app starts on port `8080` by default.

## REST API

- Endpoint: `GET /api/date-time`
- Optional header: `x-timezone`
  - Accepts IANA timezone IDs (e.g., `Europe/Paris`, `America/New_York`, `Asia/Kolkata`)
  - Accepts offsets (e.g., `+02:00`, `-05:00`, `Z`)

### Example: Without x-timezone header (defaults to `spring.jackson.time-zone`)
