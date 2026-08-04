package utilities.RequestBuilder;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Collections;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Thin, uniform wrapper over RestAssured verbs. Every module calls into this rather
 * than {@code given().when().then()} directly, so headers/auth/logging stay consistent.
 */
public class RestResource {

    public Response execute(HttpMethod method, String uri) {
        return execute(method, uri, null, Collections.emptyMap(), Collections.emptyMap());
    }

    public Response execute(HttpMethod method, String uri, Object body) {
        return execute(method, uri, body, Collections.emptyMap(), Collections.emptyMap());
    }

    public Response execute(HttpMethod method,
                            String uri,
                            Object body,
                            Map<String, String> headers,
                            Map<String, ?> queryParams) {

        RequestSpecification spec = given().spec(ReusableSpecification.base());

        if (headers != null && !headers.isEmpty()) {
            spec.headers(headers);
        }
        if (queryParams != null && !queryParams.isEmpty()) {
            spec.queryParams(queryParams);
        }
        if (body != null) {
            spec.body(body);
        }

        return switch (method) {
            case GET -> spec.get(uri);
            case POST -> spec.post(uri);
            case PUT -> spec.put(uri);
            case PATCH -> spec.patch(uri);
            case DELETE -> spec.delete(uri);
            case HEAD -> spec.head(uri);
        };
    }
}
