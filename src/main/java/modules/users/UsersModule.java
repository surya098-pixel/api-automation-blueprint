package modules.users;

import io.restassured.response.Response;
import utilities.RequestBuilder.HttpMethod;
import utilities.RequestBuilder.RestResource;
import utilities.Routes;

import java.util.Map;

/**
 * A "module" wraps all API calls for one service or resource. Step definitions
 * call into modules — they never talk to RestAssured directly.
 * <p>
 * This is the equivalent of a "page object" in UI testing.
 */
public class UsersModule {

    private final RestResource rest = new RestResource();

    public Response listUsers(int page) {
        return rest.execute(HttpMethod.GET, Routes.Users.LIST, null, Map.of(), Map.of("page", page));
    }

    public Response getUser(int id) {
        return rest.execute(HttpMethod.GET, Routes.Users.BY_ID.replace("{id}", String.valueOf(id)));
    }

    public Response createUser(Object body) {
        return rest.execute(HttpMethod.POST, Routes.Users.CREATE, body);
    }

    public Response updateUser(int id, Object body) {
        return rest.execute(HttpMethod.PUT, Routes.Users.UPDATE.replace("{id}", String.valueOf(id)), body);
    }

    public Response deleteUser(int id) {
        return rest.execute(HttpMethod.DELETE, Routes.Users.DELETE.replace("{id}", String.valueOf(id)));
    }
}
