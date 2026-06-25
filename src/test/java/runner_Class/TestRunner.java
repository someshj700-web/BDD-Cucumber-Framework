package runner_Class;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions","Hook"},
        monochrome = true,
        dryRun = false


)

public class TestRunner extends AbstractTestNGCucumberTests {


}