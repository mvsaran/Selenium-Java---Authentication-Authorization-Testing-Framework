package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverManager;

/**
 * Base test class with setup and teardown
 */
public class BaseTest {
    protected LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        DriverManager.initializeDriver();
        DriverManager.getDriver().get(ConfigReader.getBaseUrl());
        loginPage = new LoginPage(DriverManager.getDriver());
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
