import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/main/resources/featureTestCases",
        glue = {"stepDefinitions", "modules"},
        plugin = {
                "pretty",
                "html:target/cucumber-html-reports/report.html",
                "json:target/cucumber-reports/Cucumber.json",
                "junit:target/cucumber-reports/Cucumber.xml"
        },
        monochrome = true,
        publish = false
)
public class RunnerTest {
}
