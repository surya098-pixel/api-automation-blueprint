package stepDefinitions.posts;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import modules.posts.PostsModule;
import modules.users.UsersModule;
import org.assertj.core.api.Assertions;
import utilities.ScenarioContext;
import utilities.commonAssertions.CommonValidations;

/**
 * Demonstrates <b>chained requests</b> — the single most common real-world API pattern:
 * make request A, extract a value from the response, use it in request B.
 * <p>
 * Uses the shared {@link ScenarioContext} so state extracted here is visible to
 * assertion steps defined in {@code UsersSteps} (like {@code Then the response status should be N}).
 */
public class PostsSteps {

    private final UsersModule users = new UsersModule();
    private final PostsModule posts = new PostsModule();
    private final ScenarioContext ctx;

    public PostsSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @Given("I fetch the user list")
    public void fetchUserList() {
        ctx.setLastResponse(users.listUsers(1));
        CommonValidations.statusCode(ctx.getLastResponse(), 200);
    }

    @When("I extract the id of the first user")
    public void extractFirstUserId() {
        Integer id = ctx.getLastResponse().jsonPath().getInt("[0].id");
        Assertions.assertThat(id).as("extracted user id").isNotNull().isGreaterThan(0);
        ctx.put("extractedUserId", id);
    }

    @When("I list posts for the extracted user")
    public void listPostsForExtractedUser() {
        Integer id = ctx.get("extractedUserId");
        Assertions.assertThat(id).as("extractedUserId must be set").isNotNull();
        ctx.setLastResponse(posts.listPostsForUser(id));
    }

    @Then("every post in the response belongs to the extracted user")
    public void everyPostBelongsToUser() {
        Integer extracted = ctx.get("extractedUserId");
        java.util.List<Integer> userIds = ctx.getLastResponse().jsonPath().getList("userId", Integer.class);
        Assertions.assertThat(userIds)
                .as("every post's userId matches the extracted user id")
                .isNotEmpty()
                .allMatch(id -> id.equals(extracted));
    }

    @And("the response contains at least {int} posts")
    public void responseContainsAtLeastNPosts(int min) {
        int count = ctx.getLastResponse().jsonPath().getList("$").size();
        Assertions.assertThat(count).as("post count").isGreaterThanOrEqualTo(min);
    }
}
