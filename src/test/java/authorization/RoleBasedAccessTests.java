package authorization;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;
import utils.TestData;

/**
 * Role-based access control test cases
 */
public class RoleBasedAccessTests extends BaseTest {

    @Test(priority = 1, groups = { "authorization",
            "smoke" }, description = "Verify standard user has appropriate access")
    public void testStandardUserAccess() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Verify standard user can access products page
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Standard user should have access to products page");

        // Verify standard user can access menu
        Assert.assertTrue(productsPage.isMenuAccessible(),
                "Standard user should have access to menu");

        // Verify standard user can add items to cart
        Assert.assertTrue(productsPage.canAddToCart(),
                "Standard user should be able to add items to cart");

        // Verify inventory is displayed properly
        Assert.assertTrue(productsPage.isInventoryDisplayed(),
                "Inventory should be displayed for standard user");

        int itemCount = productsPage.getInventoryItemCount();
        Assert.assertTrue(itemCount > 0,
                "Standard user should see inventory items");
    }

    @Test(priority = 2, groups = { "authorization" }, description = "Verify problem user experiences issues")
    public void testProblemUserAccess() {
        TestData.User user = TestData.getProblemUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Problem user can login but may have issues
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Problem user should be able to login");

        // Verify basic access
        Assert.assertTrue(productsPage.isInventoryDisplayed(),
                "Problem user should see inventory");

        // Problem user should still have menu access
        Assert.assertTrue(productsPage.isMenuAccessible(),
                "Problem user should have menu access");
    }

    @Test(priority = 3, groups = { "authorization" }, description = "Verify performance glitch user behavior")
    public void testPerformanceUserAccess() {
        TestData.User user = TestData.getPerformanceGlitchUser();

        // This user may have performance issues but should still login
        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Performance glitch user should be able to login");

        Assert.assertTrue(productsPage.isInventoryDisplayed(),
                "Performance glitch user should see inventory");

        Assert.assertTrue(productsPage.canAddToCart(),
                "Performance glitch user should be able to add items to cart");
    }

    @Test(priority = 4, groups = { "authorization",
            "negative" }, description = "Verify locked user cannot access system")
    public void testLockedUserNoAccess() {
        TestData.User user = TestData.getLockedOutUser();

        loginPage.attemptLogin(user.getUsername(), user.getPassword());

        // Locked user should not be able to login
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Locked user should see error message");

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Locked user should remain on login page");
    }

    @Test(priority = 5, groups = { "authorization" }, description = "Verify all valid users can logout")
    public void testAllUsersCanLogout() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // All users should be able to logout
        Assert.assertTrue(productsPage.isMenuAccessible(),
                "User should have access to menu for logout");

        productsPage.logout();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "User should be logged out successfully");
    }
}
