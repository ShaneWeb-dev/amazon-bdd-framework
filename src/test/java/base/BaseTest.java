package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected static WebDriver driver;

    // Initialize browser
    public void initializeDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Quit browser
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}