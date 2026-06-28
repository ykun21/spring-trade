# Spring Trade

A Kite Connect–modeled trading backend on Spring Boot 4. It exposes a REST surface for
authentication, instrument search, and market quotes, plus a STOMP WebSocket feed for streaming
ticks. The full API is documented with OpenAPI (Swagger UI) generated from in-code annotations.

> Uses an in-memory H2 database and a simulated market feed. Not for production.

## Tech stack

- **Java 21**, **Spring Boot 4.1** / Spring Framework 7
- Spring MVC, Spring Data JPA, Bean Validation
- Spring Security with **JWT** (OAuth2 resource server, HMAC-signed via Nimbus)
- WebSocket / STOMP for the live tick feed
- **springdoc-openapi 3.0** for Swagger UI
- H2 (in-memory, default) — PostgreSQL driver also on the classpath

## Quick start

```bash
# from the spring-trade module directory
./mvnw spring-boot:run          # macOS/Linux
.\mvnw.cmd spring-boot:run      # Windows
```

App starts on **http://localhost:8080**.

| Resource            | URL                                            |
|---------------------|------------------------------------------------|
| Swagger UI          | http://localhost:8080/swagger-ui.html          |
| OpenAPI JSON        | http://localhost:8080/v3/api-docs              |
| H2 console          | http://localhost:8080/h2-console               |
| WebSocket (STOMP)   | ws://localhost:8080/ws (SockJS)                |

H2 console JDBC URL: `jdbc:h2:mem:trade_db` · user `sa` · empty password.

## Authentication

All `/api/**` endpoints and `/session/profile` require a JWT. `register` and `login` are public and
return a token.

```bash
# 1. Register (fields are sent as form/query params, not JSON)
curl -X POST "http://localhost:8080/session/register" \
  -d "userId=AB1234&password=s3cretpw&userName=Ada&email=ada@example.com"

# 2. Use the accessToken from the response on protected calls
curl "http://localhost:8080/api/v1/quote/ltp?instrument=256265" \
  -H "Authorization: Bearer <accessToken>"
```

In Swagger UI, click **Authorize** and paste the token to call protected endpoints from the browser.

Token lifetime and signing secret are configured in `application.properties`
(`app.jwt.ttl-minutes`, `app.jwt.secret`). The secret there is a dev value — override it via an
environment variable / secrets manager in any real deployment.

## API overview

Auth column: 🔓 public · 🔒 bearer token required.

### Session — `Session`
| Method | Path                 | Auth | Description                              |
|--------|----------------------|------|------------------------------------------|
| POST   | `/session/register`  | 🔓   | Create a user, issue a JWT session       |
| POST   | `/session/login`     | 🔓   | Validate credentials, issue a JWT        |
| POST   | `/session/profile`   | 🔒   | Echo the authenticated user              |

### Health — `Health`
| Method | Path             | Auth | Description                       |
|--------|------------------|------|-----------------------------------|
| GET    | `/api/v1/ping`   | 🔓   | Liveness probe                    |
| GET    | `/api/v1/echo`   | 🔓   | Echo `message` query param        |

### Instruments — `Instruments`
| Method | Path                   | Auth | Description                                  |
|--------|------------------------|------|-----------------------------------------------|
| GET    | `/api/v1/instruments`  | 🔒   | Search master by symbol/name (paginated, `q`) |

### Quotes — `Quotes`
| Method | Path                   | Auth | Description                         |
|--------|------------------------|------|--------------------------------------|
| GET    | `/api/v1/quote/ltp`    | 🔒   | Last traded price (`instrument`)     |
| GET    | `/api/v1/quote`        | 🔒   | Full OHLC quote (`instrument`)       |

Full request/response schemas, parameters, and example values are in **Swagger UI** — generated
from the `@Operation`, `@Parameter`, and `@Schema` annotations in the source.

## Live ticks (WebSocket)

- Connect (SockJS): `ws://localhost:8080/ws`
- Subscribe to broker topics under `/topic` (e.g. tick streams)
- Client → server messages are prefixed `/app`

## Project layout

```
src/main/java/com/springseason/spring_trade/
├── common/      ping/echo + auth (session) controllers, shared DTOs
├── config/      OpenAPI, Security (JWT), WebSocket
├── feed/        market feed service + quote controller + tick publisher
├── instrument/  instrument master: domain, repo, search controller
├── order/       order domain, enums, service (no REST endpoint yet)
└── user/        user domain, auth service, session DTOs
```

> Order placement logic lives in `order/service/OrderService` but is not yet wired to a REST
> controller, so it does not appear in the API docs.

## Configuration

Key settings in `src/main/resources/application.properties`:

| Property                | Default                  | Notes                          |
|-------------------------|--------------------------|--------------------------------|
| `app.jwt.secret`        | dev HMAC key             | override in production         |
| `app.jwt.ttl-minutes`   | `480`                    | token lifetime                 |
| `spring.datasource.url` | `jdbc:h2:mem:trade_db`   | in-memory; reset on restart    |
| `spring.jpa.hibernate.ddl-auto` | `create`         | schema rebuilt each boot       |

## Tests

```bash
./mvnw test
```

## Guides

The `tutorial/` directory documents how this project is built and how to take it further:

- **[BUILD-GUIDE.md](docs/BUILD-GUIDE.md)** — Part I: build the skeleton one runnable slice at a time.
- **[PRODUCTION-GUIDE.md](docs/PRODUCTION-GUIDE.md)** — Part II: take it to a production-grade
  paper-trading platform — full order lifecycle + matching engine, a believable market-data engine,
  positions/holdings, funds/margins/charges, GTT, historical candles, then errors, refresh tokens,
  rate limiting, Flyway, metrics, tests, and a Docker/CI ship pipeline.
- **[concepts/](docs/concepts/)** — deep-dives (Spring core/IoC, auto-config, JPA, REST/DTOs,
  security/JWT, WebSockets, transactions).