package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/feature",
		glue = {"stepDef", "appHooks"},
		plugin = {
				"pretty",
				"html:target/cucumber-report/index.html"
		},
		monochrome = true,
		dryRun = false,
		publish = false
)
public class Runner extends AbstractTestNGCucumberTests {

}
