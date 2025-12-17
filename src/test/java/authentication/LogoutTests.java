package authentication;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DriverManager;
import utils.TestData;

/**
 * Logout functionality test cases
 */
public class LogoutTests extends BaseTest {

    @Test(priority = 1, groups = { "authentication", "smoke" }, description = "Verify successful logout")
    public void testSuccessfulLogout() {
        TestData.User user = TestData.getStandardUser();

        // Login first
        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Should be logged in successfully");

        // Logout
        LoginPage loginPageAfterLogout = productsPage.logout();

        Assert.assertTrue(loginPageAfterLogout.isLoginPageDisplayed(),
                "Should be redirected to login page after logout");
    }

    @Test(priority = 2, groups = { "authentication",
            "security" }, description = "Verify session is cleared after logout")
    public void testSessionClearedAfterLogout() {
        TestData.User user = TestData.getStandardUser();

        // Login
        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Should be logged in successfully");

        // Logout
        productsPage.logout();

        // Try to navigate back to products page
        DriverManager.getDriver().navigate().back();

        // Should still be on login page or get redirected
        LoginPage currentPage = new LoginPage(DriverManager.getDriver());
        Assert.assertTrue(currentPage.isLoginPageDisplayed() ||
                currentPage.isErrorMessageDisplayed(),
                "Should not be able to access products page after logout");
    }

    @Test(priority = 3, groups = { "authentication",
            "security" }, description = "Verify cannot access protected pages after logout")
    public void testCannotAccessAfterLogout() {
        TestData.User user = TestData.getStandardUser();

        // Login
        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());
        String productsUrl = productsPage.getCurrentUrl();

        // Logout
        productsPage.logout();

        // Try to access products page directly
        DriverManager.getDriver().get(productsUrl);

        // Should be redirected to login or see error
        LoginPage currentPage = new LoginPage(DriverManager.getDriver());
        Assert.assertTrue(currentPage.isLoginPageDisplayed() ||
                currentPage.isErrorMessageDisplayed(),
                "Should not be able to access products page after logout");
    }
}
