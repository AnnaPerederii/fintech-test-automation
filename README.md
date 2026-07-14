# Fintech Test Automation

End-to-end test automation framework for a fintech payment platform. Combines
REST API and Web UI checks in a single JUnit 5 project — used to validate the
full flow of creating a payment page, paying through the hosted UI, and
inspecting the resulting order state via API.

## Tech Stack

| Concern              | Library / Tool                                  |
|----------------------|-------------------------------------------------|
| Language / Build     | Java 21, Maven                                  |
| Test runner          | JUnit 5 (Jupiter)                               |
| Assertions           | AssertJ                                         |
| API client           | REST Assured 5                                  |
| UI automation        | Selenide 7                                      |
| JSON / XML mapping   | Jackson (core + dataformat-xml)                 |
| Config               | Owner (aeonbits)                                |
| Boilerplate          | Lombok                                          |
| Utilities            | Guava                                           |
| Test data            | Datafaker                                       |
| Logging              | SLF4J + Logback                                 |

## Project Structure

```
src/
├── main/java/
│   ├── framework/                # ApiClient base, Configuration
│   ├── controllers/              # REST controllers (one per service area)
│   │   ├── PaymentPageController.java
│   │   └── CardPaymentController.java
│   ├── steps/
│   │   ├── api/                  # API-level test steps + signature helpers
│   │   └── ui/                   # UI-level test steps (Selenide)
│   ├── pages/                    # Selenide page objects
│   ├── enums/                    # Shared enums (e.g. Currency)
│   ├── models/                   # Request / response POJOs (Lombok @Data/@Builder)
│   │   ├── payment/createpage/
│   │   ├── payment/deactivatepage/
│   │   ├── cardpayments/
│   │   └── error/
│   └── utils/                    # JsonUtils, etc.
├── main/resources/
│   ├── general.properties        # Shared, checked-in config (URLs)
│   ├── local.properties          # Secrets, git-ignored
│   └── logback.xml               # Logging configuration
└── test/java/e2e/                # JUnit 5 end-to-end tests
```

### Layered design

1. **Framework** — `ApiClient` is the abstract base for all controllers. It
   builds a REST Assured `RequestSpecification` with base URI, JSON
   content type, and a `LoggingFilter` for request/response tracing.
2. **Controllers** — thin wrappers per service (e.g. `PaymentPageController`,
   `AlternativePaymentMethodsController`). Each overrides `getBaseUrl()` and
   exposes typed methods for individual endpoints.
3. **Steps** — business-oriented actions that compose one or more controller
   calls (or Selenide interactions). Tests only ever talk to steps.
4. **Tests** — JUnit 5 classes under `src/test/java/e2e` that describe user
   scenarios end-to-end.

## Prerequisites

- JDK 21
- Maven 3.9+ (or use the bundled wrapper `./mvnw`)
- A Chromium-based browser installed locally (for Selenide UI tests)

## Configuration

Configuration is loaded by Owner in this order (first hit wins):

1. Environment variables
2. System properties (`-D...`)
3. `classpath:local.properties` — **git-ignored**, for secrets
4. `classpath:general.properties` — shared defaults

Create `src/main/resources/local.properties` with your credentials:

```properties
public.key=api_pk_xxxxxxxxxxxxxxxxxxxx
private.key=api_sk_xxxxxxxxxxxxxxxxxxxx
```

`general.properties` already contains service URLs:

```properties
payment.page.url=https://payment-page.solidgate.com/api/v1
gate.solidgate.url=https://gate.solidgate.com/api/v1
```

You can also override any key at runtime, e.g.:

```bash
mvn test -Dpublic.key=... -Dprivate.key=...
```

## Running Tests

Run everything:

```bash
mvn test
```

Run a single test class:

```bash
mvn test -Dtest=PaymentPageE2ETests
```

Run a single test method:

```bash
mvn test -Dtest=PaymentPageE2ETests#createPaymentPagePayForOrderAndVerifySuccessfulPayment
```

## Adding a New Controller

1. Create a POJO for the request/response under `models/...` (use
   `@Data @Builder`).
2. Create a controller under `controllers/` that extends `ApiClient` and
   overrides `getBaseUrl()`.
3. Add endpoint methods that call `buildRequestSpec()` and use REST Assured
   fluent syntax.
4. Wrap the controller behind a class under `steps/api/` that expresses the
   business intent.
5. Write a JUnit 5 test under `src/test/java/e2e/` that uses only the step
   classes.

## Notes

- `local.properties` is intentionally ignored by git (see `.gitignore`) —
  never commit real API keys.
- Signature generation for authenticated requests lives in
  `steps/api/SignatureGenerator.java`.
- Request/response logging goes through REST Assured's `RequestLoggingFilter`
  and `ResponseLoggingFilter` registered in `ApiClient`. Framework logs use
  SLF4J with a Logback backend; console pattern and levels are configured in
  `src/main/resources/logback.xml`.
