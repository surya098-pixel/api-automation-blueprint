# Contributing

Thanks for your interest in improving **api-automation-blueprint**! Issues, discussions, and pull requests are all welcome.

## Ways to help

- 🐛 [Report a bug](../../issues/new?template=bug_report.md)
- 💡 [Request a feature](../../issues/new?template=feature_request.md)
- 📖 Improve the README, examples, or Javadoc
- 🧪 Add a new module, step definitions, or feature file
- ⚡ Refactor for clarity or better DX

## Local development

```bash
git clone https://github.com/surya098-pixel/api-automation-blueprint.git
cd api-automation-blueprint

mvn -B verify                                     # runs everything, generates report
mvn verify -Dcucumber.filter.tags="@smoke"        # only smoke tests
mvn verify -Denv=staging                          # switch environment
```

Requires **JDK 17+** and **Maven 3.9+**.

## Pull request checklist

- [ ] `mvn -B verify` passes locally
- [ ] New endpoints added to `Routes.java`, not hardcoded in modules
- [ ] Step definitions call modules, not RestAssured directly
- [ ] Assertions use `CommonValidations` where possible
- [ ] Feature files tagged appropriately (`@smoke`, `@regression`, per-service tag)
- [ ] README updated if user-facing behavior changed
- [ ] Commit messages describe the *why*, not just the *what*
- [ ] Branch is rebased on `main`

## Layer responsibilities (don't break)

| Layer | Does | Never does |
|---|---|---|
| feature files | Business scenarios (Gherkin) | Contains code |
| stepDefinitions | Bind Gherkin, call modules, assert | Call RestAssured directly |
| modules | Wrap all endpoints for one service | Assert |
| utilities/RequestBuilder | Wrap RestAssured with logging + base spec | Know business logic |
| framework/config | Load environments, resolve auth | Talk to the network |

## Code of Conduct

Be kind. Assume good intent. If something is wrong, [open an issue](../../issues/new).

## Questions?

[Start a discussion](../../discussions) — happy to help.
