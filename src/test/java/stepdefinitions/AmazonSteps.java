package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.AmazonPage;

public class AmazonSteps extends BaseTest {

    AmazonPage amazonPage = new AmazonPage(driver);

    @Given("User is on Amazon homepage")
    public void openHomePage() {
        amazonPage.openHomePage();
    }

    @When("User searches for {string}")
    public void searchProduct(String product) {
        amazonPage.searchProduct(product);
    }

    @And("User selects the first product")
    public void selectProduct() {
        amazonPage.selectFirstProduct();
    }

    @And("User adds product to cart")
    public void addToCart() {
        amazonPage.addToCart();
    }

    @Then("Product should be added successfully")
    public void verifyProductAdded() {
        Assert.assertTrue(amazonPage.isProductAdded());
    }
}