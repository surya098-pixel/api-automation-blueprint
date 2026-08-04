package utilities;

import io.restassured.response.Response;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

/**
 * Shared, scenario-scoped state — wired between step classes by cucumber-picocontainer.
 * <p>
 * Cucumber creates a fresh instance of each step class per scenario. Without a
 * dependency-injected shared object, step classes cannot see each other's
 * {@code lastResponse}, and chained scenarios that span multiple step classes
 * (e.g. {@code UsersSteps} extracts a value, then {@code PostsSteps} uses it)
 * silently break — the second class sees a {@code null} response.
 * <p>
 * Any step class that needs shared state accepts this via constructor injection.
 * Picocontainer resolves it automatically (dep is on the classpath).
 */
@Getter
@Setter
public class ScenarioContext {

    private Response lastResponse;

    /** General-purpose key/value store for extracted values across steps. */
    private final Map<String, Object> store = new HashMap<>();

    public void put(String key, Object value) {
        store.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) store.get(key);
    }

    public void clear() {
        lastResponse = null;
        store.clear();
    }
}
