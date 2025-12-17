package authentication;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;
import utils.ConfigReader;
import utils.DriverManager;
import utils.TestData;

/**
 * Session management test cases
 */
public class SessionTests extends BaseTest {

    @Test(priority = 1, groups = { "authentication", "session" }, description = "Verify session persists across pages")
    public void testSessionPersistence() {
        TestData.User user = TestData.getStandardUser();

        // Login
        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Should be logged in successfully");

        // Navigate to cart
        productsPage.clickShoppingCart();

        // Navigate back to products
        DriverManager.getDriver().navigate().back();

        // Should still be logged in
        ProductsPage currentPage = new ProductsPage(DriverManager.getDriver());
        Assert.assertTrue(currentPage.isProductsPageDisplayed(),
                "Session should persist across page navigation");
    }

    @Test(priority = 2, groups = { "authentication",
            "security" }, description = "Verify cannot access protected pages without login")
    public void testDirectURLAccess() {
        // Try to access products page directly without login
        DriverManager.getDriver().get(ConfigReader.getBaseUrl() + "/inventory.html");

        // Should be redirected to login page or see error
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("saucedemo.com") &&
                !currentUrl.contains("inventory.html"),
                "Should not be able to access inventory page without login");
    }

    @Test(priority = 3, groups = { "authentication",
            "session" }, description = "Verify session behavior with page refresh")
    public void testSessionWithPageRefresh() {
        TestData.User user = TestData.getStandardUser();

        // Login
        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Should be logged in successfully");

        // Refresh page
        DriverManager.getDriver().navigate().refresh();

        // Should still be logged in
        ProductsPage currentPage = new ProductsPage(DriverManager.getDriver());
        Assert.assertTrue(currentPage.isProductsPageDisplayed(),
                "Session should persist after page refresh");
    }

    @Test(priority = 4, groups = { "authentication", "session" }, description = "Verify cart state persists in session")
    public void testCartStatePersistence() {
        TestData.User user = TestData.getStandardUser();

        // Login
        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Add item to cart
        productsPage.addFirstItemToCart();
        String cartCount = productsPage.getCartBadgeCount();
        Assert.assertEquals(cartCount, "1", "Cart should have 1 item");

        // Navigate to cart and back
        productsPage.clickShoppingCart();
        DriverManager.getDriver().navigate().back();

        // Cart count should persist
        ProductsPage currentPage = new ProductsPage(DriverManager.getDriver());
        String newCartCount = currentPage.getCartBadgeCount();
        Assert.assertEquals(newCartCount, "1",
                "Cart state should persist across navigation");
    }
}
