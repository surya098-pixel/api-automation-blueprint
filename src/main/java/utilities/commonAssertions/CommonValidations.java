package utilities.commonAssertions;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

/**
 * Reusable assertions — status, response time, schema validation.
 * Call these from step definitions instead of hand-rolling {@code assertEquals} everywhere.
 */
public final class CommonValidations {
    private CommonValidations() {}

    public static void statusCode(Response response, int expected) {
        Assertions.assertThat(response.getStatusCode())
                .as("HTTP status code")
                .isEqualTo(expected);
    }

    public static void responseTimeUnder(Response response, long millis) {
        Assertions.assertThat(response.getTime())
                .as("Response time (ms)")
                .isLessThan(millis);
    }

    /**
     * Validate the response body against a JSON schema on the classpath
     * (e.g. {@code schema/users/user-list.schema.json}).
     */
    public static void matchesSchema(Response response, String schemaClasspathPath) {
        response.then().assertThat().body(
                JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaClasspathPath)
        );
    }

    public static void jsonPathEquals(Response response, String jsonPath, Object expected) {
        Object actual = response.jsonPath().get(jsonPath);
        Assertions.assertThat(actual)
                .as("JSONPath: " + jsonPath)
                .isEqualTo(expected);
    }

    public static void jsonPathNotNull(Response response, String jsonPath) {
        Assertions.assertThat((Object) response.jsonPath().get(jsonPath))
                .as("JSONPath: " + jsonPath)
                .isNotNull();
    }
}
