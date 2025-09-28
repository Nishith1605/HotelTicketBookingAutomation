package Baseclass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LibraryClass {

    protected static WebDriver driver;
    protected static Properties config = new Properties();
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);

    // Load config.properties
    public static void loadConfig() {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/Configuration.Properties/Config.property");
            config.load(fis);
            logger.info("Loaded configuration properties.");
        } catch (IOException e) {
            logger.error("Failed to load configuration: " + e.getMessage());
        }
    }

    // Initialize browser based on config
    public static void initializeBrowser() {
        loadConfig();
        String browser = config.getProperty("browser", "chrome");
        int implicitWait = Integer.parseInt(config.getProperty("implicitWait", "10"));

        logger.info("Launching browser: " + browser);

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            logger.error("Unsupported browser in config file.");
            throw new RuntimeException("Unsupported browser");
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        logger.info("Browser launched and maximized with implicit wait: " + implicitWait + " seconds");
    }

    // Open hotel booking application URL
    public static void openHotelBooking() {
        String url = config.getProperty("hotelUrl");
        driver.get(url);
        logger.info("Navigated to Hotel Booking URL: " + url);
    }

    // Open ticket booking application URL
    public static void openTicketBooking() {
        String url = config.getProperty("ticketUrl");
        driver.get(url);
        logger.info("Navigated to Ticket Booking URL: " + url);
    }

    // Close the browser
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed successfully.");
        }
    }

    // Get WebDriver instance
    public static WebDriver getDriver() {
        return driver;
    }
}
