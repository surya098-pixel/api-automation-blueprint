package stepDefinitions.users;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import modules.users.UsersModule;
import utilities.JacksonUtils;
import utilities.ScenarioContext;
import utilities.commonAssertions.CommonValidations;

import java.util.Map;

public class UsersSteps {

    private final UsersModule users = new UsersModule();
    private final ScenarioContext ctx;

    public UsersSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @Given("I request page {int} of users")
    public void requestPageOfUsers(int page) {
        ctx.setLastResponse(users.listUsers(page));
    }

    @When("I fetch user with id {int}")
    public void fetchUser(int id) {
        ctx.setLastResponse(users.getUser(id));
    }

    @When("I create a user with name {string} and job {string}")
    public void createUser(String name, String job) {
        ctx.setLastResponse(users.createUser(Map.of("name", name, "job", job)));
    }

    @When("I update user {int} with name {string} and job {string}")
    public void updateUser(int id, String name, String job) {
        ctx.setLastResponse(users.updateUser(id, Map.of("name", name, "job", job)));
    }

    @When("I delete user {int}")
    public void deleteUser(int id) {
        ctx.setLastResponse(users.deleteUser(id));
    }

    @Then("the response status should be {int}")
    public void assertStatus(int expected) {
        CommonValidations.statusCode(ctx.getLastResponse(), expected);
    }

    @Then("the response time should be under {int} ms")
    public void assertResponseTime(int millis) {
        CommonValidations.responseTimeUnder(ctx.getLastResponse(), millis);
    }

    @Then("the response should match schema {string}")
    public void assertSchema(String schemaPath) {
        CommonValidations.matchesSchema(ctx.getLastResponse(), schemaPath);
    }

    @Then("the response field {string} should equal {string}")
    public void assertFieldEquals(String jsonPath, String expected) {
        CommonValidations.jsonPathEquals(ctx.getLastResponse(), jsonPath, expected);
    }

    @Then("the response field {string} should not be null")
    public void assertFieldNotNull(String jsonPath) {
        CommonValidations.jsonPathNotNull(ctx.getLastResponse(), jsonPath);
    }

    @Then("the response is logged")
    public void logResponse() {
        System.out.println(JacksonUtils.toJson(ctx.getLastResponse().as(Map.class)));
    }
}
