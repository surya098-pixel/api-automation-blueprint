package utilities.RequestBuilder;

import framework.config.Configuration;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Central place to build the base request spec — content type, base URI, auth header,
 * CurlBuilder filter for logging. Every module goes through this.
 */
public final class ReusableSpecification {

    private ReusableSpecification() {}

    public static RequestSpecification base() {
        var env = Configuration.get().getActiveEnvironment();

        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(env.getBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.URI)
                .addFilter(new CurlBuilder());

        if (env.getAuthToken() != null && !env.getAuthToken().isBlank()) {
            builder.addHeader("Authorization", "Bearer " + env.getAuthToken());
        }

        return builder.build();
    }
}
