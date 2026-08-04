package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void before(Scenario scenario) {
        log.info("\n========== START: {} ==========", scenario.getName());
    }

    @After
    public void after(Scenario scenario) {
        log.info("========== END: {} [{}] ==========\n", scenario.getName(), scenario.getStatus());
    }
}
