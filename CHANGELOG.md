# Changelog

All notable changes to this project will be documented here.
Format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/); versioning follows [SemVer](https://semver.org/).

## [Unreleased]

## [0.2.0] - 2026-08-05

### Added
- **Chained request example** — `Posts.feature` fetches a user, extracts their id, lists their posts, and verifies every returned post's `userId` matches
- `PostsModule` with `listPostsForUser(userId)` — real correlation between `/users` and `/posts`
- **WireMock example** — `src/test/java/wiremock/WireMockExampleTest.java` demonstrates contract testing, error-path simulation, and request verification
- `wiremock-standalone` dep (test scope)
- **`ScenarioContext`** wired via `cucumber-picocontainer` — shared state (lastResponse + kv store) across step classes
- Surefire now runs both Cucumber runner and plain JUnit `*Test.java` tests
- **Live sample report** auto-deployed to GitHub Pages on every push to `main`

### Changed
- `RunnerTest` glue reduced to `stepDefinitions` (modules don't contain glue code)
- Both step classes now share state via `ScenarioContext` constructor injection instead of private fields

[0.2.0]: https://github.com/surya098-pixel/api-automation-blueprint/releases/tag/v0.2.0

## [0.1.0] - 2026-08-05

### Added
- Initial public release
- RestAssured + Cucumber BDD framework in Java 17
- Layered architecture: framework/config → utilities → modules → stepDefinitions → features
- `RestResource` — uniform wrapper over RestAssured verbs
- `CurlBuilder` filter — every request logged as a copy-pasteable cURL command
- `ReusableSpecification` — shared base request spec (base URI, content type, auth, filters)
- `CommonValidations` — reusable assertions (status, response time, JSON schema, JSONPath)
- Environment switching via `-Denv=qa|staging|prod`
- Auth token read from `API_AUTH_TOKEN` env var (never committed)
- Tag-driven Cucumber execution (`@smoke`, `@regression`, per-service tag)
- JSON schema validation example
- Sample tests run against `jsonplaceholder.typicode.com` (public, no auth)
- GitHub Actions CI with `env` + `tags` workflow inputs
- Cucumber HTML + JSON reports uploaded as CI artifacts
- NOTICE file with attributions for RestAssured, Cucumber, Jackson, JUnit, Lombok, SLF4J, Logback

[Unreleased]: https://github.com/surya098-pixel/api-automation-blueprint/compare/v0.1.0...HEAD
[0.1.0]: https://github.com/surya098-pixel/api-automation-blueprint/releases/tag/v0.1.0
