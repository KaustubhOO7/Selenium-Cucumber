package hooks;

import Web.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class Hooks {

    @Before
    public void launchBrowser(){
        DriverFactory.initDriver();
    }

    @After
    public void closeDriver(){
       // DriverFactory.quitDriver();
    }

    @AfterStep
    public void takeScreenShot(Scenario scenario){
        if(scenario.isFailed()){
            byte[] screenshot = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Product_Page_Screenshot");
        }
    }
}
