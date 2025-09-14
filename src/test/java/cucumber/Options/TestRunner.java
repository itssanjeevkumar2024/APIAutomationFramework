package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

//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-github token
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/feature", plugin = { "pretty",
		"json:target/jsonReports/cucumber-report.json", // <--- add this
		"html:target/cucumber-html-report" }, // optional HTML,
		monochrome = true, glue = { "stepDefination" })
public class TestRunner {

}
