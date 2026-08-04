package stepDefinitions.posts;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import modules.posts.PostsModule;
import modules.users.UsersModule;
import org.assertj.core.api.Assertions;
import utilities.commonAssertions.CommonValidations;

/**
 * Demonstrates <b>chained requests</b> — the single most common real-world API pattern:
 * make request A, extract a value from the response, use it in request B.
 * <p>
 * Here we fetch a user, extract their id, then list only that user's posts and
 * verify every post is actually linked back to them via {@code userId}.
 */
public class PostsSteps {

    private final UsersModule users = new UsersModule();
    private final PostsModule posts = new PostsModule();

    private Response lastResponse;
    private Integer extractedUserId;

    @Given("I fetch the user list")
    public void fetchUserList() {
        lastResponse = users.listUsers(1);
        CommonValidations.statusCode(lastResponse, 200);
    }

    @When("I extract the id of the first user")
    public void extractFirstUserId() {
        extractedUserId = lastResponse.jsonPath().getInt("[0].id");
        Assertions.assertThat(extractedUserId).as("extracted user id").isNotNull().isGreaterThan(0);
    }

    @When("I list posts for the extracted user")
    public void listPostsForExtractedUser() {
        Assertions.assertThat(extractedUserId).as("extracted user id must be set").isNotNull();
        lastResponse = posts.listPostsForUser(extractedUserId);
    }

    @Then("every post in the response belongs to the extracted user")
    public void everyPostBelongsToUser() {
        java.util.List<Integer> userIds = lastResponse.jsonPath().getList("userId", Integer.class);
        Assertions.assertThat(userIds)
                .as("every post's userId matches the extracted user id")
                .isNotEmpty()
                .allMatch(id -> id.equals(extractedUserId));
    }

    @And("the response contains at least {int} posts")
    public void responseContainsAtLeastNPosts(int min) {
        int count = lastResponse.jsonPath().getList("$").size();
        Assertions.assertThat(count).as("post count").isGreaterThanOrEqualTo(min);
    }
}
