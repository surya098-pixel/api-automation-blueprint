package stepDefinitions.users;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import modules.users.UsersModule;
import utilities.JacksonUtils;
import utilities.commonAssertions.CommonValidations;

import java.util.Map;

public class UsersSteps {

    private final UsersModule users = new UsersModule();
    private Response lastResponse;
    private Integer createdUserId;

    @Given("I request page {int} of users")
    public void requestPageOfUsers(int page) {
        lastResponse = users.listUsers(page);
    }

    @When("I fetch user with id {int}")
    public void fetchUser(int id) {
        lastResponse = users.getUser(id);
    }

    @When("I create a user with name {string} and job {string}")
    public void createUser(String name, String job) {
        lastResponse = users.createUser(Map.of("name", name, "job", job));
        Object id = lastResponse.jsonPath().get("id");
        if (id != null) {
            createdUserId = Integer.parseInt(id.toString());
        }
    }

    @When("I update user {int} with name {string} and job {string}")
    public void updateUser(int id, String name, String job) {
        lastResponse = users.updateUser(id, Map.of("name", name, "job", job));
    }

    @When("I delete user {int}")
    public void deleteUser(int id) {
        lastResponse = users.deleteUser(id);
    }

    @Then("the response status should be {int}")
    public void assertStatus(int expected) {
        CommonValidations.statusCode(lastResponse, expected);
    }

    @Then("the response time should be under {int} ms")
    public void assertResponseTime(int millis) {
        CommonValidations.responseTimeUnder(lastResponse, millis);
    }

    @Then("the response should match schema {string}")
    public void assertSchema(String schemaPath) {
        CommonValidations.matchesSchema(lastResponse, schemaPath);
    }

    @Then("the response field {string} should equal {string}")
    public void assertFieldEquals(String jsonPath, String expected) {
        CommonValidations.jsonPathEquals(lastResponse, jsonPath, expected);
    }

    @Then("the response field {string} should not be null")
    public void assertFieldNotNull(String jsonPath) {
        CommonValidations.jsonPathNotNull(lastResponse, jsonPath);
    }

    @Then("the response is logged")
    public void logResponse() {
        System.out.println(JacksonUtils.toJson(lastResponse.as(Map.class)));
    }
}
