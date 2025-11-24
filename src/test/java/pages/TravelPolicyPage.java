package pages;

import org.openqa.selenium.WebDriver;

/**
 * Page object for selecting continent and moving to the date selection page.
 *
 * This class handles:
 * - Clicking the "First Time Purchase" button
 * - Selecting a continent
 * - Clicking the "Next" button to proceed to the Dates page
 */
public class TravelPolicyPage extends BasePage {

    /**
     * Constructor initializes the page with WebDriver instance.
     * @param driver WebDriver instance
     */
    public TravelPolicyPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicks the "First Time Purchase" button.
     */
    public void clickFirstTimeButton() {
        waitUntilClickable("firstTimeBtn").click();
    }

    /**
     * Selects a continent by its locator.
     * @param continent Locator key for the continent
     */
    public void selectContinent(String continent) {
        waitUntilClickable(continent).click();
    }

    /**
     * Clicks the "Next" button to go to the Dates page.
     */
    public void clickNextDates() {
        waitUntilClickable("nextToDatesBtn").click();
    }
}
