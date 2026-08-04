# Changelog

All notable changes to this project will be documented here.
Format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/); versioning follows [SemVer](https://semver.org/).

## [Unreleased]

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
