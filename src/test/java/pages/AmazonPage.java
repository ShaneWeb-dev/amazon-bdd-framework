package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.ArrayList;

public class AmazonPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public AmazonPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open Amazon Homepage
    public void openHomePage() {
        driver.get("https://www.amazon.com/");
        driver.manage().window().maximize();
    }

    // Search Product
    public void searchProduct(String product) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));

        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.clear();
        searchBox.sendKeys(product);

        driver.findElement(By.id("nav-search-submit-button")).click();
    }

    // Select First Product
    public void selectFirstProduct() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a")
        ));

        WebElement firstProduct = driver.findElement(
                By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a")
        );

        firstProduct.click();

        // Switch to new tab if opened
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }

    // Add To Cart
    public void addToCart() {

        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));

        driver.findElement(By.id("add-to-cart-button")).click();
    }

    // Verify Product Added
    public boolean isProductAdded() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Added to Cart')]")
        ));

        return driver.findElement(
                By.xpath("//h1[contains(text(),'Added to Cart')]")
        ).isDisplayed();
    }
}