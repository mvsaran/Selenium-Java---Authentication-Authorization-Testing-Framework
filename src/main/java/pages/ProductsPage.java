package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object Model for Products Page (Post-Login)
 */
public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "app_logo")
    private WebElement appLogo;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(css = ".btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartLink;

    @FindBy(id = "inventory_container")
    private WebElement inventoryContainer;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if products page is displayed
     */
    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(pageTitle) &&
                getElementText(pageTitle).equals("Products");
    }

    /**
     * Get page title text
     */
    public String getPageTitleText() {
        return getElementText(pageTitle);
    }

    /**
     * Open menu
     */
    public ProductsPage openMenu() {
        clickElement(menuButton);
        return this;
    }

    /**
     * Click logout
     */
    public LoginPage logout() {
        openMenu();
        clickElement(logoutLink);
        return new LoginPage(driver);
    }

    /**
     * Check if menu is accessible
     */
    public boolean isMenuAccessible() {
        try {
            clickElement(menuButton);
            waitForElementToBeVisible(logoutLink);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if user can add items to cart
     */
    public boolean canAddToCart() {
        return !addToCartButtons.isEmpty() && addToCartButtons.get(0).isDisplayed();
    }

    /**
     * Add first item to cart
     */
    public ProductsPage addFirstItemToCart() {
        if (!addToCartButtons.isEmpty()) {
            clickElement(addToCartButtons.get(0));
        }
        return this;
    }

    /**
     * Get number of items in inventory
     */
    public int getInventoryItemCount() {
        return inventoryItems.size();
    }

    /**
     * Check if shopping cart is displayed
     */
    public boolean isShoppingCartDisplayed() {
        return isElementDisplayed(shoppingCartLink);
    }

    /**
     * Click shopping cart
     */
    public void clickShoppingCart() {
        clickElement(shoppingCartLink);
    }

    /**
     * Check if inventory container is displayed
     */
    public boolean isInventoryDisplayed() {
        return isElementDisplayed(inventoryContainer);
    }

    /**
     * Get cart badge count (number of items in cart)
     */
    public String getCartBadgeCount() {
        try {
            WebElement badge = shoppingCartLink.findElement(org.openqa.selenium.By.className("shopping_cart_badge"));
            return badge.getText();
        } catch (Exception e) {
            return "0";
        }
    }
}
