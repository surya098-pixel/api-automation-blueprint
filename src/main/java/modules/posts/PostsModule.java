package modules.posts;

import io.restassured.response.Response;
import utilities.RequestBuilder.HttpMethod;
import utilities.RequestBuilder.RestResource;
import utilities.Routes;

import java.util.Map;

/**
 * Wraps the Posts and User→Posts endpoints. Used by the chained-request example.
 */
public class PostsModule {

    private final RestResource rest = new RestResource();

    public Response listPosts() {
        return rest.execute(HttpMethod.GET, Routes.Posts.LIST);
    }

    public Response getPost(int id) {
        return rest.execute(HttpMethod.GET, Routes.Posts.BY_ID.replace("{id}", String.valueOf(id)));
    }

    /** Fetches all posts owned by a given user (real correlation between /users and /posts). */
    public Response listPostsForUser(int userId) {
        return rest.execute(HttpMethod.GET, Routes.Posts.LIST, null, Map.of(), Map.of("userId", userId));
    }
}
