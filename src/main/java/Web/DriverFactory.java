package Web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.util.Properties;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> drivers = new ThreadLocal<>();

    public static void initDriver() {
        Properties properties = null;
        try{
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/global.properties");
            properties = new Properties();
            properties.load(fis);



        String browser = System.getProperty("browser");
        if(browser == null || browser.isEmpty()){
            browser = properties.getProperty("browser");
        }

        if (browser.equalsIgnoreCase("chrome")) {
            drivers.set(new ChromeDriver());
        } else if (browser.equalsIgnoreCase("firefox")) {
            drivers.set(new FirefoxDriver());
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        getDriver().manage().window().maximize();
        getDriver().get(properties.getProperty("url"));

        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static synchronized WebDriver getDriver() {
        return drivers.get();
    }

    public static void quitDriver() {
        if (drivers.get() != null) {
            drivers.get().quit();
            drivers.remove();
        }
    }

}
