package authentication;

import base.BaseTest;
import constants.UserRoles;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;
import utils.TestData;

/**
 * Authentication test cases for login functionality
 */
public class LoginTests extends BaseTest {

    @Test(priority = 1, groups = { "authentication",
            "smoke" }, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        TestData.User user = TestData.getStandardUser();

        ProductsPage productsPage = loginPage.login(user.getUsername(), user.getPassword());

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Products page should be displayed after successful login");
        Assert.assertEquals(productsPage.getPageTitleText(), "Products",
                "Page title should be 'Products'");
    }

    @Test(priority = 2, groups = { "authentication",
            "negative" }, description = "Verify error message with invalid username")
    public void testInvalidUsername() {
        TestData.User user = TestData.getInvalidUser();

        loginPage.attemptLogin(user.getUsername(), user.getPassword());

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), UserRoles.INVALID_CREDENTIALS_ERROR,
                "Error message should match expected text");
    }

    @Test(priority = 3, groups = { "authentication",
            "negative" }, description = "Verify error message with invalid password")
    public void testInvalidPassword() {
        TestData.User user = TestData.getUserWithInvalidPassword();

        loginPage.attemptLogin(user.getUsername(), user.getPassword());

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), UserRoles.INVALID_CREDENTIALS_ERROR,
                "Error message should match expected text");
    }

    @Test(priority = 4, groups = { "authentication", "negative" }, description = "Verify locked out user cannot login")
    public void testLockedOutUser() {
        TestData.User user = TestData.getLockedOutUser();

        loginPage.attemptLogin(user.getUsername(), user.getPassword());

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for locked out user");
        Assert.assertEquals(loginPage.getErrorMessage(), UserRoles.LOCKED_OUT_ERROR,
                "Error message should indicate user is locked out");
    }

    @Test(priority = 5, groups = { "authentication", "negative" }, description = "Verify error with empty credentials")
    public void testEmptyCredentials() {
        loginPage.clickLoginButton();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for empty credentials");
        Assert.assertEquals(loginPage.getErrorMessage(), UserRoles.USERNAME_REQUIRED_ERROR,
                "Error message should indicate username is required");
    }

    @Test(priority = 6, groups = { "authentication", "negative" }, description = "Verify error with empty password")
    public void testEmptyPassword() {
        TestData.User user = TestData.getStandardUser();

        loginPage.enterUsername(user.getUsername());
        loginPage.clickLoginButton();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for empty password");
        Assert.assertEquals(loginPage.getErrorMessage(), UserRoles.PASSWORD_REQUIRED_ERROR,
                "Error message should indicate password is required");
    }

    @Test(priority = 7, groups = { "authentication", "security" }, description = "Verify SQL injection prevention")
    public void testSQLInjection() {
        TestData.User user = TestData.getSQLInjectionUser();

        loginPage.attemptLogin(user.getUsername(), user.getPassword());

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "SQL injection should be prevented");
        Assert.assertEquals(loginPage.getErrorMessage(), UserRoles.INVALID_CREDENTIALS_ERROR,
                "Error message should indicate invalid credentials");
    }

    @Test(priority = 8, groups = { "authentication",
            "smoke" }, description = "Verify login page elements are displayed")
    public void testLoginPageElements() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed");
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(),
                "Username field should be displayed");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(),
                "Password field should be displayed");
    }
}
