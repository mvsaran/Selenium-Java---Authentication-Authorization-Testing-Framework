package authorization;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;
import utils.TestData;

/**
 * Permission validation test cases
 */
public class PermissionTests extends BaseTest {

    @Test(priority = 1, groups = { "authorization", "smoke" }, description = "Verify users can add items to cart")
    public void testAddToCartPermission() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Verify add to cart permission
        Assert.assertTrue(productsPage.canAddToCart(),
                "User should have permission to add items to cart");

        // Add item and verify
        productsPage.addFirstItemToCart();
        String cartCount = productsPage.getCartBadgeCount();
        Assert.assertEquals(cartCount, "1",
                "Cart should show 1 item after adding");
    }

    @Test(priority = 2, groups = { "authorization" }, description = "Verify users can access shopping cart")
    public void testShoppingCartAccess() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Verify shopping cart is accessible
        Assert.assertTrue(productsPage.isShoppingCartDisplayed(),
                "Shopping cart should be accessible");

        // Click cart and verify navigation
        productsPage.clickShoppingCart();
        String currentUrl = productsPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("cart.html"),
                "Should navigate to cart page");
    }

    @Test(priority = 3, groups = { "authorization" }, description = "Verify menu access permission")
    public void testMenuAccessPermission() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Verify menu access
        Assert.assertTrue(productsPage.isMenuAccessible(),
                "User should have permission to access menu");
    }

    @Test(priority = 4, groups = { "authorization" }, description = "Verify inventory view permission")
    public void testInventoryViewPermission() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Verify inventory is visible
        Assert.assertTrue(productsPage.isInventoryDisplayed(),
                "User should have permission to view inventory");

        int itemCount = productsPage.getInventoryItemCount();
        Assert.assertTrue(itemCount > 0,
                "User should see inventory items");
    }

    @Test(priority = 5, groups = { "authorization" }, description = "Verify problem user has limited functionality")
    public void testProblemUserPermissions() {
        TestData.User user = TestData.getProblemUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Problem user should have basic permissions
        Assert.assertTrue(productsPage.isInventoryDisplayed(),
                "Problem user should see inventory");

        Assert.assertTrue(productsPage.isMenuAccessible(),
                "Problem user should have menu access");

        // Note: Problem user may have issues with some functionality
        // but should still have basic access permissions
    }

    @Test(priority = 6, groups = { "authorization" }, description = "Verify multiple items can be added to cart")
    public void testMultipleItemsPermission() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        // Add first item
        productsPage.addFirstItemToCart();
        String cartCount1 = productsPage.getCartBadgeCount();
        Assert.assertEquals(cartCount1, "1",
                "Cart should show 1 item");

        // Verify user can continue adding items (permission maintained)
        Assert.assertTrue(productsPage.canAddToCart(),
                "User should still have permission to add more items");
    }
}
