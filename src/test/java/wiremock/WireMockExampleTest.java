package wiremock;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Standalone example — <b>contract testing with WireMock</b>.
 * <p>
 * Runs the API test suite against a locally-hosted mock server instead of a real API.
 * This is what you use when:
 * <ul>
 *   <li>The upstream API is flaky, slow, or costs money per call</li>
 *   <li>You need to test error paths (500s, timeouts, malformed JSON) that a real API won't reliably return</li>
 *   <li>You want to verify your client sends the right requests (URL, headers, body)</li>
 *   <li>You need to run tests offline (CI without network access to the real API)</li>
 * </ul>
 * <p>
 * This example uses a plain JUnit test rather than Cucumber, to keep the WireMock lifecycle
 * simple and self-contained. A production setup would put the server start/stop in
 * Cucumber {@code @BeforeAll} / {@code @AfterAll} hooks and inject the mock URL into
 * {@code environments.json}.
 */
public class WireMockExampleTest {

    private WireMockServer server;

    @Before
    public void startServer() {
        server = new WireMockServer(wireMockConfig().dynamicPort());
        server.start();
        RestAssured.baseURI = "http://localhost:" + server.port();
    }

    @After
    public void stopServer() {
        server.stop();
    }

    @Test
    public void mockStubServesConfiguredResponse() {
        server.stubFor(get(urlEqualTo("/api/health"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"status\":\"ok\",\"version\":\"1.2.3\"}")));

        Response response = RestAssured.given().get("/api/health");

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getString("status")).isEqualTo("ok");
        assertThat(response.jsonPath().getString("version")).isEqualTo("1.2.3");
    }

    @Test
    public void mockReproducesA500ForErrorPathTesting() {
        server.stubFor(post(urlEqualTo("/api/orders"))
                .willReturn(aResponse()
                        .withStatus(500)
                        .withBody("Internal Server Error")));

        Response response = RestAssured.given()
                .contentType("application/json")
                .body("{\"item\":\"widget\"}")
                .post("/api/orders");

        assertThat(response.statusCode()).isEqualTo(500);
    }

    @Test
    public void wireMockVerifiesTheClientSentTheExpectedRequest() {
        server.stubFor(put(urlEqualTo("/api/users/42"))
                .willReturn(aResponse().withStatus(204)));

        RestAssured.given()
                .contentType("application/json")
                .body("{\"name\":\"morpheus\"}")
                .put("/api/users/42");

        // Assert the client sent exactly the request we expected — this is contract testing.
        server.verify(putRequestedFor(urlEqualTo("/api/users/42"))
                .withHeader("Content-Type", equalTo("application/json"))
                .withRequestBody(matchingJsonPath("$.name", equalTo("morpheus"))));
    }
}
