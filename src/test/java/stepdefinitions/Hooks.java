package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks extends BaseTest {

    @Before
    public void setUp() {
        initializeDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        // Take screenshot if scenario fails
        if (scenario.isFailed()) {

            final byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failed Screenshot");
        }

        // Quit browser
        if (driver != null) {
            driver.quit();
        }
    }
}