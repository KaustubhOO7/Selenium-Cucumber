package Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

//We can give and,or and not relation in tags to run multiple scenarios like @SmokeTest and @RegressionTest
@CucumberOptions(
        features = "src/test/java/feature",
        glue = {"stepDefinition","hooks"},
        tags = "@ProductSearch",
        monochrome = true,
plugin = {"summary","html:target/cucumber.html",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
         "rerun:target/failed_scenarios.txt"})
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios(ITestContext context){
        return super.scenarios(context);
    }

}
