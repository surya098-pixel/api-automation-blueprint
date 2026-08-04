package framework.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;

import java.io.InputStream;
import java.util.Map;

/**
 * Loads environments.json from the classpath and exposes the active {@link Environment}
 * selected by system property {@code -Denv=<name>} (defaults to {@code qa}).
 */
@Getter
public class Configuration {

    private static Configuration instance;

    private final Environment activeEnvironment;

    private Configuration() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("config/environments.json")) {
            if (in == null) {
                throw new IllegalStateException("config/environments.json not found on classpath");
            }
            Map<String, Environment> environments = new ObjectMapper().readValue(
                    in,
                    new ObjectMapper().getTypeFactory().constructMapType(Map.class, String.class, Environment.class)
            );

            String envName = System.getProperty("env", "qa");
            Environment env = environments.get(envName);
            if (env == null) {
                throw new IllegalArgumentException("Unknown environment: " + envName + ". Available: " + environments.keySet());
            }
            env.setName(envName);
            // Allow token override from env var (never commit tokens)
            String tokenOverride = System.getenv("API_AUTH_TOKEN");
            if (tokenOverride != null && !tokenOverride.isBlank()) {
                env.setAuthToken(tokenOverride);
            }
            this.activeEnvironment = env;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    public static synchronized Configuration get() {
        if (instance == null) {
            instance = new Configuration();
        }
        return instance;
    }
}
