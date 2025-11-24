package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.*;

import java.io.FileInputStream;
import java.time.LocalDate;
import java.util.Properties;

/**
 * Test class for end-to-end travel booking flow.
 *
 * This test covers:
 * - Opening the home page
 * - Selecting first-time purchase options
 * - Choosing a continent
 * - Selecting departure and return dates
 * - Validating total trip days
 * - Proceeding to the passengers page
 * - Validating the final page URL
 */
public class TravelTest {

    /**
     * Main test method for the travel booking flow.
     * @throws Exception if properties files cannot be read
     */
    @Test
    public void testTravelFlow() throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // -------------------------
            // Load dynamic date configuration from properties file
            // -------------------------
            Properties data = new Properties();
            data.load(new FileInputStream("src/test/resources/dates.properties"));

            int departDays = Integer.parseInt(data.getProperty("departureDaysFromToday"));
            int returnDays = Integer.parseInt(data.getProperty("returnDaysAfterDeparture"));

            // -------------------------
            // Calculate the actual departure and return dates
            // -------------------------
            LocalDate today = LocalDate.now();
            LocalDate departureDate = today.plusDays(departDays);
            LocalDate returnDate = departureDate.plusDays(returnDays - 1);

            // -------------------------
            // Initialize page objects
            // -------------------------
            TravelPolicyPage policyPage = new TravelPolicyPage(driver);
            TravelDatesPage datesPage = new TravelDatesPage(driver);

            // -------------------------
            // Step 1 - Open Home Page
            // -------------------------
            policyPage.openHome();
            Thread.sleep(1000); // wait 1 sec to visualize action

            // -------------------------
            // Step 2 - Click first-time purchase button
            // -------------------------
            policyPage.clickFirstTimeButton();
            Thread.sleep(1000);

            // -------------------------
            // Step 3 - Select continent
            // -------------------------
            policyPage.selectContinent("continentEurope");
            Thread.sleep(1000);

            // -------------------------
            // Step 4 - Go to Dates page
            // -------------------------
            policyPage.clickNextDates();
            Thread.sleep(1000);

            // -------------------------
            // Step 5 - Select departure and return dates
            // -------------------------
            datesPage.selectDepartureDate(departureDate);
            Thread.sleep(500);
            datesPage.selectReturnDate(returnDate);
            Thread.sleep(500);

            // -------------------------
            // Step 6 - Validate total trip days
            // -------------------------
            int actualDays = datesPage.getTotalDays();
            Assert.assertEquals(actualDays, returnDays, "❌ Days count mismatch!");
            Thread.sleep(500);

            // -------------------------
            // Step 7 - Next to passengers page
            // -------------------------
            datesPage.clickNextPassengers();
            Thread.sleep(1000);

            // -------------------------
            // Step 8 - Validate passengers page URL
            // -------------------------
            Properties loc = new Properties();
            loc.load(new FileInputStream("src/test/resources/locators.properties"));
            String expectedUrl = loc.getProperty("passengerPage");

            Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "❌ Wrong final URL!");
            Thread.sleep(1000);

        } finally {
            // -------------------------
            // Always close browser
            // -------------------------
            driver.quit();
        }
    }
}
