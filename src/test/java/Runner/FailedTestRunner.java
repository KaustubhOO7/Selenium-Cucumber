package Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

//We can give and,or and not relation in tags to run multiple scenarios like @SmokeTest and @RegressionTest
@CucumberOptions(
        features = "@target/failed_scenarios.txt",
        glue = {"stepDefinition","hooks"},
        monochrome = true,
plugin = {"summary","html:target/cucumber.html",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})
public class FailedTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios(ITestContext context){
        return super.scenarios(context);
    }

}
