package demo;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import utils.DriverManager;
import utils.TestData;

/**
 * Simple demo test to verify framework setup
 */
public class SimpleLoginTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        DriverManager.initializeDriver();
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.getBaseUrl());
        loginPage = new LoginPage(driver);
    }

    @Test(groups = { "demo" }, description = "Simple login test")
    public void testLogin() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Products page should be displayed");
        System.out.println("✓ Login test passed!");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
