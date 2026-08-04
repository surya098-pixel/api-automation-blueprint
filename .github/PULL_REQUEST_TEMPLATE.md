## Summary
<!-- What changed and why. Keep it short. -->

## Type of change
- [ ] Bug fix
- [ ] New feature (new module / step definitions / feature file)
- [ ] Docs / examples
- [ ] Refactor / cleanup
- [ ] CI / tooling

## Checklist
- [ ] `mvn -B verify` passes locally
- [ ] New endpoints added to `Routes.java`, not hardcoded in modules
- [ ] Step definitions call modules (not RestAssured directly)
- [ ] Assertions use `CommonValidations` where possible
- [ ] Feature files tagged (`@smoke`, `@regression`, per-service tag)
- [ ] README / docs updated if user-facing behavior changed
- [ ] Commit message explains the *why*
- [ ] Branch rebased on `main`
