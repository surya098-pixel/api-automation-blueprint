# api-automation-blueprint

> Production-grade **RestAssured + Cucumber BDD** API testing framework in **Java 17**.
> A drop-in blueprint for teams building enterprise-scale API test suites.

[![API Tests](https://github.com/surya098-pixel/api-automation-blueprint/actions/workflows/api-tests.yml/badge.svg)](https://github.com/surya098-pixel/api-automation-blueprint/actions/workflows/api-tests.yml)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org)
[![RestAssured](https://img.shields.io/badge/RestAssured-5.5-25A162)](https://rest-assured.io)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.20-23D96C?logo=cucumber&logoColor=white)](https://cucumber.io)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

---

## Why this template exists

Most RestAssured examples on the internet are single-file demos. Real teams need **layered architecture**, **environment management**, **BDD-driven test cases**, **JSON schema validation**, **reusable request specs**, and **cURL logging** — set up once, so writing a new test takes 5 minutes not 5 hours.

This template captures that architecture in a **generic, forkable form**.

| Feature | Included |
|---|---|
| Java 17 + Maven | ✅ |
| RestAssured 5.x + JSON Schema Validator | ✅ |
| Cucumber 7 BDD (Gherkin features) | ✅ |
| Layered architecture: **framework → utilities → modules → stepDefinitions → features** | ✅ |
| Environment switching via `-Denv=qa\|staging\|prod` | ✅ |
| Auth token via `API_AUTH_TOKEN` env var (never committed) | ✅ |
| Every request auto-logged as a copy-pasteable **cURL** command | ✅ |
| Reusable request spec (base URI, headers, auth, filters) | ✅ |
| Common assertions helper (status, response time, schema, JSONPath) | ✅ |
| JSON schema contract testing | ✅ |
| Tag-driven execution (`@smoke`, `@regression`, `@users`) | ✅ |
| GitHub Actions CI with tag/env inputs | ✅ |
| Cucumber HTML + JSON reports | ✅ |
| Lombok, AssertJ, SLF4J + Logback | ✅ |

---

## Quick start

```bash
git clone https://github.com/surya098-pixel/api-automation-blueprint.git
cd api-automation-blueprint

mvn -B verify                                     # runs everything, generates report
mvn verify -Dcucumber.filter.tags="@smoke"        # only smoke tests
mvn verify -Denv=staging                          # switch environment
mvn verify -Dcucumber.filter.tags="@users and not @wip"
```

Open the report:

```bash
open target/cucumber-html-reports/report.html
```

---

## Architecture

```
src/
├── main/
│   ├── java/
│   │   ├── framework/config/          # Environment + Configuration singleton
│   │   ├── utilities/
│   │   │   ├── RequestBuilder/        # RestAssured wrapper — RestResource, ReusableSpec, CurlBuilder
│   │   │   ├── commonAssertions/      # Reusable status/schema/JSONPath assertions
│   │   │   ├── Routes.java            # All endpoint paths, one place
│   │   │   └── JacksonUtils.java      # ObjectMapper + resource loading
│   │   ├── modules/                   # Per-service API wrappers (the "page object" of APIs)
│   │   │   └── users/UsersModule.java
│   │   └── stepDefinitions/           # Cucumber glue — thin, calls modules
│   │       ├── Hooks.java
│   │       └── users/UsersSteps.java
│   └── resources/
│       ├── config/environments.json   # qa/staging/prod base URLs
│       ├── featureTestCases/          # Gherkin .feature files organized per service
│       │   └── users/Users.feature
│       ├── schema/                    # JSON schemas for response contract validation
│       │   └── users/user-list.schema.json
│       ├── testData/                  # JSON payloads per service
│       │   └── users/create-user.json
│       └── logback.xml
└── test/java/RunnerTest.java          # Cucumber JUnit runner
```

### The layers, and why

| Layer | Responsibility | Never does |
|---|---|---|
| **feature files** | Business-readable scenarios | Contain code |
| **stepDefinitions** | Bind Gherkin to Java, call modules, assert | Call RestAssured directly |
| **modules** | One class per service — every endpoint call lives here | Assert |
| **utilities/RequestBuilder** | Wrap RestAssured with logging + base spec | Know about business logic |
| **framework/config** | Load environments, resolve auth | Talk to the network |

Assertions live in `commonAssertions/`, not scattered across step defs — so when you standardize a check (e.g. always assert `response time < 3s`), you change one file.

---

## Adding a new service in 4 steps

1. **Endpoints** — add to `utilities/Routes.java`:
   ```java
   public static final class Orders {
       public static final String LIST = "/api/orders";
       public static final String BY_ID = "/api/orders/{id}";
   }
   ```
2. **Module** — one class wrapping the endpoints:
   ```java
   public class OrdersModule {
       private final RestResource rest = new RestResource();
       public Response listOrders() {
           return rest.execute(HttpMethod.GET, Routes.Orders.LIST);
       }
   }
   ```
3. **Step definitions** — bind Gherkin phrasing:
   ```java
   @When("I list orders")
   public void listOrders() { lastResponse = orders.listOrders(); }
   ```
4. **Feature file** — write the scenario in `src/main/resources/featureTestCases/orders/Orders.feature`.

Done. No config to update, no runner to edit.

---

## Environment & secrets

- Base URLs live in `src/main/resources/config/environments.json`.
- Switch env: `mvn verify -Denv=staging`.
- **Auth tokens are read from `API_AUTH_TOKEN` env var — never committed.** In GitHub Actions, set it as a repo secret. Locally: `export API_AUTH_TOKEN=xxx`.

---

## CI

`.github/workflows/api-tests.yml` runs on every push and PR. Manual runs via `workflow_dispatch` accept:

- **env** — `qa`, `staging`, or `prod`
- **tags** — any Cucumber tag expression (e.g. `@smoke and not @wip`)

HTML reports are uploaded as artifacts on every run, pass or fail.

---

## Inspired by

Enterprise-scale API test frameworks used in production e-commerce platforms — where the same layered pattern scales to hundreds of services and thousands of scenarios. This is that pattern, distilled and generalized.

Sample tests hit [JSONPlaceholder](https://jsonplaceholder.typicode.com) — a free public REST demo API — so `mvn verify` works out of the box with zero setup.

## Part of the QA Blueprint series

Three companion templates that cover the QA automation stack end-to-end:

| | Repo | Stack | For |
|---|---|---|---|
| 🎭 | [qa-automation-blueprint](https://github.com/surya098-pixel/qa-automation-blueprint) | Playwright + TypeScript | UI end-to-end tests |
| 🥒 | **api-automation-blueprint** *(you are here)* | RestAssured + Cucumber + Java | API contract & regression |
| 🚀 | [load-testing-blueprint](https://github.com/surya098-pixel/load-testing-blueprint) | Gatling + Java | Load, stress & spike |

## License & attribution

This project (the template itself) is released under the **MIT License** — see [LICENSE](LICENSE).
Third-party dependencies (RestAssured, Cucumber, Jackson, etc.) are declared in `pom.xml` and resolved from Maven Central at build time — none of their code is redistributed here. Full attribution and trademark disclaimers are in [NOTICE](NOTICE).

© 2026 [Surya Reddy](https://github.com/surya098-pixel)

---

<sub>💡 If this template saved you time, [give it a star](../../stargazers) — it helps others find it. Track growth on [star-history](https://star-history.com/#surya098-pixel/api-automation-blueprint&Date).</sub>
