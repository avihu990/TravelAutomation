package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

/**
 * BasePage class provides shared utilities for all pages.
 *
 * This class handles:
 * - Loading locators from properties file
 * - Creating WebDriverWait
 * - Converting locator keys to By objects
 * - Waiting for elements to be visible or clickable
 * - Opening the home page
 */
public class BasePage {

    protected WebDriver driver;
    protected Properties loc;
    protected WebDriverWait wait;

    /**
     * Constructor initializes WebDriver and loads locators.
     * @param driver WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;

        // Load locators from locators.properties
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("locators.properties")) {
            loc = new Properties();
            loc.load(in);
        } catch (Exception e) {
            e.printStackTrace();
        }

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Converts a locator key from the properties file into a By object.
     * Supports dynamic arguments for String.format.
     * @param key locator key in properties file
     * @param args optional arguments for formatting
     * @return By object for Selenium
     */
    protected By getBy(String key, String... args) {
        String locator = loc.getProperty(key);

        if (args.length > 0)
            locator = String.format(locator, (Object[]) args);

        if (locator.startsWith("id:"))
            return By.id(locator.replace("id:", ""));

        return By.xpath(locator);
    }

    /**
     * Waits until an element is visible.
     * @param key locator key
     * @param args optional formatting arguments
     * @return visible WebElement
     */
    public WebElement waitUntilVisible(String key, String... args) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(getBy(key, args)));
    }

    /**
     * Waits until an element is clickable.
     * @param key locator key
     * @param args optional formatting arguments
     * @return clickable WebElement
     */
    public WebElement waitUntilClickable(String key, String... args) {
        return wait.until(ExpectedConditions.elementToBeClickable(getBy(key, args)));
    }

    /**
     * Opens the home page using the URL from properties.
     */
    public void openHome() {
        driver.get(loc.getProperty("home.url"));
    }
}
