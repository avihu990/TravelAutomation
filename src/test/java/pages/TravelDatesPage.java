package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Page object for selecting travel dates in the booking flow.
 *
 * This class handles:
 * - Selecting departure and return dates
 * - Navigating months if the date is not visible
 * - Retrieving total number of days
 * - Proceeding to the next passengers screen
 */
public class TravelDatesPage extends BasePage {

    WebDriverWait wait;
    DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Constructor initializes WebDriverWait.
     * @param driver WebDriver instance
     */
    public TravelDatesPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Selects a specific date in the calendar.
     * If the date is not visible, navigates forward month by month until it is found.
     * @param date LocalDate to select
     */
    public void selectDate(LocalDate date) {
        String d = date.format(format);
        By dateLocator = By.xpath("//button[@data-hrl-bo='" + d + "']");
        By nextMonthButton = By.xpath("(//button[@data-hrl-bo='arrow-forward'])[2]");

        int maxTries = 12; // to avoid infinite loop
        int tries = 0;

        while (tries < maxTries) {
            try {
                WebElement dateElement = driver.findElement(dateLocator);
                if (dateElement.isDisplayed() && dateElement.isEnabled()) {
                    dateElement.click();
                    return;
                }
            } catch (NoSuchElementException e) {
                // date not found in the current month, continue to click next month
            }

            // click the next month button and wait 0.5 seconds
            wait.until(ExpectedConditions.elementToBeClickable(nextMonthButton)).click();
            try {
                Thread.sleep(500); // 0.5 second wait to allow calendar to update
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
            tries++;
        }

        throw new RuntimeException("Date " + d + " not found after navigating months");
    }

    /**
     * Selects the departure date.
     * @param departureDate LocalDate for departure
     * @return the selected departure date
     */
    public LocalDate selectDepartureDate(LocalDate departureDate) {
        selectDate(departureDate);
        return departureDate;
    }

    /**
     * Selects the return date.
     * @param returnDate LocalDate for return
     * @return the selected return date
     */
    public LocalDate selectReturnDate(LocalDate returnDate) {
        selectDate(returnDate);
        return returnDate;
    }

    /**
     * Retrieves the total number of days between departure and return.
     * @return total trip days
     */
    public int getTotalDays() {
        WebElement days = waitUntilVisible("daysTotal");
        return Integer.parseInt(days.getText().replaceAll("[^0-9]", ""));
    }

    /**
     * Clicks the next button to proceed to the passengers screen.
     */
    public void clickNextPassengers() {
        waitUntilClickable("nextToPassengersBtn").click();
    }
}
