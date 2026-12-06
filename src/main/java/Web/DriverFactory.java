package Web;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> drivers = new ThreadLocal<>();

    public static void initDriver() {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/global.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not load global.properties", e);
        }

        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        String browser = System.getProperty("browser");
        if (browser == null || browser.isEmpty()) {
            browser = properties.getProperty("browser");
        }

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments(
                    "--window-size=1920,1080",
                    "--no-sandbox",
                    "--disable-dev-shm-usage",
                    "--disable-gpu"
            );
            drivers.set(new ChromeDriver(options));

        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("-headless");
            }
            drivers.set(new FirefoxDriver(options));

        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        if (headless) {
            getDriver().manage().window().setSize(new Dimension(1920, 1080));
        } else {
            getDriver().manage().window().maximize();
        }

        getDriver().get(properties.getProperty("url"));
    }

    public static WebDriver getDriver() {
        return drivers.get();
    }

    public static void quitDriver() {
        if (drivers.get() != null) {
            drivers.get().quit();
            drivers.remove();
        }
    }
}