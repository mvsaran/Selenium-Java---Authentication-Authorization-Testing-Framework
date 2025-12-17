# 🔐 Selenium Java - Authentication & Authorization Testing Framework

[![Selenium](https://img.shields.io/badge/Selenium-4.16.1-green.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.8.0-red.svg)](https://testng.org/)
[![Java](https://img.shields.io/badge/Java-11-blue.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-orange.svg)](https://maven.apache.org/)

A comprehensive Selenium Java framework demonstrating **authentication** and **authorization** testing automation using real-world scenarios with the **SauceDemo** application.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Scenarios](#test-scenarios)
- [How Authentication & Authorization Are Verified](#how-authentication--authorization-are-verified)
- [Framework Architecture](#framework-architecture)
- [Reporting](#reporting)
- [Best Practices](#best-practices)
- [Author](#author)

## 🎯 Overview

This framework demonstrates how to automate **authentication** and **authorization** testing using Selenium WebDriver with Java. It uses the **SauceDemo** application (https://www.saucedemo.com/) as a real demo to showcase:

- ✅ Login/Logout functionality testing
- ✅ Session management validation
- ✅ Role-based access control (RBAC) testing
- ✅ Permission validation
- ✅ Security testing (SQL injection, unauthorized access)
- ✅ Negative testing scenarios

## ✨ Features

- 🎨 **Page Object Model (POM)** design pattern
- 🔄 **Reusable components** and utilities
- 🧪 **TestNG** for test execution and reporting
- 🚀 **WebDriverManager** for automatic driver management
- 📊 **Multiple test groups** (smoke, authentication, authorization, security, negative)
- 🔧 **Configurable** via properties file
- 📝 **Comprehensive test coverage**
- 🎯 **Multiple user roles** testing
- 🛡️ **Security testing** included

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 11+ | Programming Language |
| Selenium WebDriver | 4.16.1 | Browser Automation |
| TestNG | 7.8.0 | Test Framework |
| WebDriverManager | 5.6.3 | Driver Management |
| ExtentReports | 5.1.1 | Test Reporting |
| Maven | 3.6+ | Build Tool |

## 📁 Project Structure

```
Authentication/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── pages/                    # Page Object Models
│   │       │   ├── BasePage.java
│   │       │   ├── LoginPage.java
│   │       │   └── ProductsPage.java
│   │       ├── utils/                    # Utility Classes
│   │       │   ├── DriverManager.java
│   │       │   ├── ConfigReader.java
│   │       │   └── TestData.java
│   │       └── constants/                # Constants
│   │           └── UserRoles.java
│   └── test/
│       ├── java/
│       │   ├── authentication/           # Authentication Tests
│       │   │   ├── LoginTests.java
│       │   │   ├── LogoutTests.java
│       │   │   └── SessionTests.java
│       │   ├── authorization/            # Authorization Tests
│       │   │   ├── RoleBasedAccessTests.java
│       │   │   └── PermissionTests.java
│       │   └── base/                     # Base Test Class
│       │       └── BaseTest.java
│       └── resources/
│           ├── testng.xml                # TestNG Configuration
│           └── config.properties         # Application Configuration
├── pom.xml                               # Maven Configuration
└── README.md                             # Documentation
```

## 📋 Prerequisites

Before running this framework, ensure you have:

- ✅ **Java JDK 11** or higher installed
- ✅ **Maven 3.6+** installed
- ✅ **Chrome/Firefox/Edge** browser installed
- ✅ **Internet connection** (for downloading dependencies and accessing demo app)

### Verify Installation

```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

## 🚀 Installation

### Step 1: Clone or Download the Project

```bash
cd C:\Users\mvsar\Projects\Authentication
```

### Step 2: Install Dependencies

```bash
mvn clean install
```

This will download all required dependencies including:
- Selenium WebDriver
- TestNG
- WebDriverManager
- ExtentReports
- Log4j

## ⚙️ Configuration

The framework is configured via `src/test/resources/config.properties`:

```properties
# Application Configuration
base.url=https://www.saucedemo.com
browser=chrome                    # Options: chrome, firefox, edge
headless=false                    # Set to true for headless execution

# Wait Times (in seconds)
implicit.wait=10
explicit.wait=20
page.load.timeout=30

# Test Users
standard.user=standard_user
locked.user=locked_out_user
problem.user=problem_user
performance.user=performance_glitch_user
default.password=secret_sauce
```

### Customization Options

- **Browser**: Change `browser` property to `chrome`, `firefox`, or `edge`
- **Headless Mode**: Set `headless=true` for CI/CD environments
- **Timeouts**: Adjust wait times based on your network speed

## 🧪 Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Test Groups

#### Smoke Tests Only
```bash
mvn clean test -Dgroups=smoke
```

#### Authentication Tests Only
```bash
mvn clean test -Dgroups=authentication
```

#### Authorization Tests Only
```bash
mvn clean test -Dgroups=authorization
```

#### Security Tests Only
```bash
mvn clean test -Dgroups=security
```

#### Negative Tests Only
```bash
mvn clean test -Dgroups=negative
```

### Run Specific Test Class

```bash
mvn clean test -Dtest=LoginTests
mvn clean test -Dtest=RoleBasedAccessTests
```

### Run in Headless Mode

```bash
mvn clean test -Dheadless=true
```

## 📝 Test Scenarios

### 🔐 Authentication Tests

#### LoginTests.java
- ✅ **testValidLogin**: Verify successful login with valid credentials
- ✅ **testInvalidUsername**: Verify error with invalid username
- ✅ **testInvalidPassword**: Verify error with invalid password
- ✅ **testLockedOutUser**: Verify locked user cannot login
- ✅ **testEmptyCredentials**: Verify error with empty fields
- ✅ **testEmptyPassword**: Verify error with empty password
- ✅ **testSQLInjection**: Verify SQL injection prevention
- ✅ **testLoginPageElements**: Verify login page elements display

#### LogoutTests.java
- ✅ **testSuccessfulLogout**: Verify successful logout
- ✅ **testSessionClearedAfterLogout**: Verify session cleared after logout
- ✅ **testCannotAccessAfterLogout**: Verify cannot access protected pages after logout

#### SessionTests.java
- ✅ **testSessionPersistence**: Verify session persists across pages
- ✅ **testDirectURLAccess**: Verify cannot access protected pages without login
- ✅ **testSessionWithPageRefresh**: Verify session persists after refresh
- ✅ **testCartStatePersistence**: Verify cart state persists in session

### 🛡️ Authorization Tests

#### RoleBasedAccessTests.java
- ✅ **testStandardUserAccess**: Verify standard user has appropriate access
- ✅ **testProblemUserAccess**: Verify problem user experiences issues
- ✅ **testPerformanceUserAccess**: Verify performance glitch user behavior
- ✅ **testLockedUserNoAccess**: Verify locked user cannot access system
- ✅ **testAllUsersCanLogout**: Verify all valid users can logout

#### PermissionTests.java
- ✅ **testAddToCartPermission**: Verify users can add items to cart
- ✅ **testShoppingCartAccess**: Verify users can access shopping cart
- ✅ **testMenuAccessPermission**: Verify menu access permission
- ✅ **testInventoryViewPermission**: Verify inventory view permission
- ✅ **testProblemUserPermissions**: Verify problem user has limited functionality
- ✅ **testMultipleItemsPermission**: Verify multiple items can be added

## 🔍 How Authentication & Authorization Are Verified

This section explains **how** the framework verifies authentication and authorization in tests, with detailed examples and verification strategies.

---

### 🔐 Authentication Verification

Authentication testing ensures that **only valid users can access the system** and that **invalid attempts are properly rejected**.

#### 1. **Valid Login Verification**

**What We Verify:**
- User can successfully login with correct credentials
- User is redirected to the correct page after login
- Login page elements are no longer visible
- Protected page elements are now accessible

**Example Test:**
```java
@Test(groups = {"authentication", "smoke"})
public void testValidLogin() {
    // Get test user credentials
    TestData.User user = TestData.getStandardUser();
    
    // Perform login action
    ProductsPage productsPage = loginPage.login(
        user.getUsername(),  // "standard_user"
        user.getPassword()   // "secret_sauce"
    );
    
    // VERIFICATION 1: Check if products page is displayed
    Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
        "Products page should be displayed after successful login");
    
    // VERIFICATION 2: Check page title
    Assert.assertEquals(productsPage.getPageTitleText(), "Products", 
        "Page title should be 'Products'");
}
```

**Verification Strategy:**
1. ✅ **Page Navigation** - Verify redirect to protected page (`/inventory.html`)
2. ✅ **Page Elements** - Verify protected page elements are visible
3. ✅ **Page Title** - Verify correct page title is displayed
4. ✅ **URL Validation** - Verify URL contains expected path

---

#### 2. **Invalid Credentials Verification**

**What We Verify:**
- Invalid username is rejected
- Invalid password is rejected
- Appropriate error messages are displayed
- User remains on login page

**Example Test:**
```java
@Test(groups = {"authentication", "negative"})
public void testInvalidUsername() {
    // Get invalid user credentials
    TestData.User user = TestData.getInvalidUser();
    
    // Attempt login with invalid credentials
    loginPage.attemptLogin(user.getUsername(), user.getPassword());
    
    // VERIFICATION 1: Error message is displayed
    Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
        "Error message should be displayed");
    
    // VERIFICATION 2: Error message text is correct
    Assert.assertEquals(loginPage.getErrorMessage(), 
        UserRoles.INVALID_CREDENTIALS_ERROR,
        "Error message should match expected text");
}
```

**Verification Strategy:**
1. ✅ **Error Display** - Verify error message element is visible
2. ✅ **Error Text** - Verify error message contains correct text
3. ✅ **Page State** - Verify user remains on login page
4. ✅ **No Redirect** - Verify no navigation to protected pages

**Expected Error Messages:**
- Invalid credentials: `"Epic sadface: Username and password do not match any user in this service"`
- Empty username: `"Epic sadface: Username is required"`
- Empty password: `"Epic sadface: Password is required"`
- Locked user: `"Epic sadface: Sorry, this user has been locked out."`

---

#### 3. **Session Management Verification**

**What We Verify:**
- Session persists across page navigation
- Session persists after page refresh
- Session state (cart items) is maintained
- Direct URL access without login is prevented

**Example Test:**
```java
@Test(groups = {"authentication", "session"})
public void testSessionPersistence() {
    TestData.User user = TestData.getStandardUser();
    
    // Login
    ProductsPage productsPage = loginPage.login(
        user.getUsername(), 
        user.getPassword()
    );
    
    // VERIFICATION 1: Initial login successful
    Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
        "Should be logged in successfully");
    
    // Navigate to cart
    productsPage.clickShoppingCart();
    
    // Navigate back to products
    DriverManager.getDriver().navigate().back();
    
    // VERIFICATION 2: Session persists - still logged in
    ProductsPage currentPage = new ProductsPage(DriverManager.getDriver());
    Assert.assertTrue(currentPage.isProductsPageDisplayed(), 
        "Session should persist across page navigation");
}
```

**Verification Strategy:**
1. ✅ **Navigation Persistence** - Session maintained during forward/back navigation
2. ✅ **Refresh Persistence** - Session maintained after page refresh
3. ✅ **State Persistence** - Cart items/user state maintained
4. ✅ **Unauthorized Access** - Direct URL access without login is blocked

---

#### 4. **Logout Verification**

**What We Verify:**
- User can successfully logout
- Session is cleared after logout
- Cannot access protected pages after logout
- Redirected to login page

**Example Test:**
```java
@Test(groups = {"authentication", "smoke"})
public void testSuccessfulLogout() {
    TestData.User user = TestData.getStandardUser();
    
    // Login first
    ProductsPage productsPage = loginPage.login(
        user.getUsername(), 
        user.getPassword()
    );
    
    // VERIFICATION 1: Login successful
    Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
        "Should be logged in successfully");
    
    // Perform logout
    LoginPage loginPageAfterLogout = productsPage.logout();
    
    // VERIFICATION 2: Redirected to login page
    Assert.assertTrue(loginPageAfterLogout.isLoginPageDisplayed(), 
        "Should be redirected to login page after logout");
}
```

**Verification Strategy:**
1. ✅ **Logout Action** - Verify logout button is accessible and clickable
2. ✅ **Page Redirect** - Verify redirect to login page
3. ✅ **Session Cleared** - Verify cannot access protected pages
4. ✅ **Re-login Required** - Verify must login again to access system

---

#### 5. **Security Testing Verification**

**What We Verify:**
- SQL injection attempts are prevented
- XSS attacks are prevented
- Session hijacking is prevented
- Brute force protection (locked user)

**Example Test:**
```java
@Test(groups = {"authentication", "security"})
public void testSQLInjection() {
    // Attempt SQL injection
    TestData.User user = TestData.getSQLInjectionUser();
    
    loginPage.attemptLogin(user.getUsername(), user.getPassword());
    
    // VERIFICATION 1: SQL injection prevented
    Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
        "SQL injection should be prevented");
    
    // VERIFICATION 2: Error message shown
    Assert.assertEquals(loginPage.getErrorMessage(), 
        UserRoles.INVALID_CREDENTIALS_ERROR,
        "Error message should indicate invalid credentials");
}
```

**Verification Strategy:**
1. ✅ **Input Validation** - Malicious input is rejected
2. ✅ **Error Handling** - Appropriate error messages shown
3. ✅ **No Bypass** - Cannot bypass authentication
4. ✅ **Account Lockout** - Locked users cannot access system

---

### 🛡️ Authorization Verification

Authorization testing ensures that **authenticated users have appropriate permissions** and **access is restricted based on user roles**.

#### 1. **Role-Based Access Control (RBAC) Verification**

**What We Verify:**
- Different user roles have different access levels
- Standard users have full access
- Problem users experience expected issues
- Locked users cannot access the system

**Example Test:**
```java
@Test(groups = {"authorization", "smoke"})
public void testStandardUserAccess() {
    TestData.User user = TestData.getStandardUser();
    
    // Login as standard user
    ProductsPage productsPage = loginPage.login(
        user.getUsername(), 
        user.getPassword()
    );
    
    // VERIFICATION 1: Can access products page
    Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
        "Standard user should have access to products page");
    
    // VERIFICATION 2: Can access menu
    Assert.assertTrue(productsPage.isMenuAccessible(), 
        "Standard user should have access to menu");
    
    // VERIFICATION 3: Can add items to cart
    Assert.assertTrue(productsPage.canAddToCart(), 
        "Standard user should be able to add items to cart");
    
    // VERIFICATION 4: Inventory is displayed
    Assert.assertTrue(productsPage.isInventoryDisplayed(), 
        "Inventory should be displayed for standard user");
    
    // VERIFICATION 5: Has inventory items
    int itemCount = productsPage.getInventoryItemCount();
    Assert.assertTrue(itemCount > 0, 
        "Standard user should see inventory items");
}
```

**Verification Strategy:**
1. ✅ **Page Access** - Verify user can access role-appropriate pages
2. ✅ **Feature Access** - Verify user can access role-appropriate features
3. ✅ **Menu Access** - Verify menu items are accessible
4. ✅ **Content Visibility** - Verify appropriate content is visible

**User Role Comparison:**

| Verification | Standard User | Problem User | Performance User | Locked User |
|--------------|---------------|--------------|------------------|-------------|
| Can Login | ✅ Yes | ✅ Yes | ✅ Yes | ❌ No |
| Access Products | ✅ Yes | ✅ Yes | ✅ Yes (slow) | ❌ No |
| View Inventory | ✅ Yes | ⚠️ Issues | ✅ Yes | ❌ No |
| Add to Cart | ✅ Yes | ⚠️ Issues | ✅ Yes | ❌ No |
| Access Menu | ✅ Yes | ✅ Yes | ✅ Yes | ❌ No |

---

#### 2. **Permission Verification**

**What We Verify:**
- Users have permission to perform allowed actions
- Users can add items to cart
- Users can access shopping cart
- Users can view inventory
- Users can access menu

**Example Test:**
```java
@Test(groups = {"authorization", "smoke"})
public void testAddToCartPermission() {
    TestData.User user = TestData.getStandardUser();
    
    // Login
    ProductsPage productsPage = loginPage.login(
        user.getUsername(), 
        user.getPassword()
    );
    
    // VERIFICATION 1: Add to cart permission exists
    Assert.assertTrue(productsPage.canAddToCart(), 
        "User should have permission to add items to cart");
    
    // Add item to cart
    productsPage.addFirstItemToCart();
    
    // VERIFICATION 2: Item added successfully
    String cartCount = productsPage.getCartBadgeCount();
    Assert.assertEquals(cartCount, "1", 
        "Cart should show 1 item after adding");
}
```

**Verification Strategy:**
1. ✅ **Button Visibility** - Verify action buttons are visible
2. ✅ **Button Enabled** - Verify buttons are clickable/enabled
3. ✅ **Action Success** - Verify action completes successfully
4. ✅ **State Update** - Verify application state updates correctly

**Permission Checks:**

| Permission | How We Verify |
|------------|---------------|
| **Add to Cart** | Button is visible and clickable; cart count increases |
| **View Cart** | Cart icon is visible and clickable; cart page loads |
| **View Inventory** | Inventory container is displayed; items are visible |
| **Access Menu** | Menu button is clickable; menu items are displayed |
| **Logout** | Logout link is accessible; logout action succeeds |

---

#### 3. **Unauthorized Access Prevention**

**What We Verify:**
- Cannot access protected pages without login
- Cannot access pages after logout
- Locked users cannot access any pages
- Invalid sessions are rejected

**Example Test:**
```java
@Test(groups = {"authentication", "security"})
public void testDirectURLAccess() {
    // Try to access products page directly without login
    DriverManager.getDriver().get(
        ConfigReader.getBaseUrl() + "/inventory.html"
    );
    
    // VERIFICATION: Should be redirected or blocked
    String currentUrl = DriverManager.getDriver().getCurrentUrl();
    Assert.assertTrue(
        currentUrl.contains("saucedemo.com") && 
        !currentUrl.contains("inventory.html"),
        "Should not be able to access inventory page without login"
    );
}
```

**Verification Strategy:**
1. ✅ **URL Redirect** - Unauthorized access redirects to login
2. ✅ **Error Display** - Appropriate error messages shown
3. ✅ **Page Block** - Protected content not displayed
4. ✅ **Session Check** - Invalid sessions are rejected

---

### 📊 Verification Techniques Summary

#### **Authentication Verification Techniques**

| Technique | What We Check | Example |
|-----------|---------------|---------|
| **Page Navigation** | URL changes to expected page | `currentUrl.contains("/inventory.html")` |
| **Element Visibility** | Expected elements are displayed | `productsPage.isProductsPageDisplayed()` |
| **Error Messages** | Correct error text is shown | `loginPage.getErrorMessage()` |
| **Session State** | Session persists/clears appropriately | Navigate and verify still logged in |
| **Redirect Behavior** | Proper redirects occur | Logout redirects to login page |

#### **Authorization Verification Techniques**

| Technique | What We Check | Example |
|-----------|---------------|---------|
| **Feature Access** | User can access allowed features | `productsPage.canAddToCart()` |
| **Content Visibility** | Appropriate content is visible | `productsPage.getInventoryItemCount() > 0` |
| **Action Permissions** | User can perform allowed actions | `productsPage.addFirstItemToCart()` |
| **State Changes** | Actions update state correctly | Cart count increases after add |
| **Role Differences** | Different roles have different access | Compare standard vs problem user |

---

### 🎯 Key Verification Points

#### ✅ **Authentication Verification Checklist**
- [ ] Valid credentials allow login
- [ ] Invalid credentials are rejected
- [ ] Error messages are displayed correctly
- [ ] Session persists across navigation
- [ ] Session clears after logout
- [ ] Direct URL access is prevented
- [ ] Security attacks are prevented

#### ✅ **Authorization Verification Checklist**
- [ ] Standard users have full access
- [ ] Different roles have appropriate access
- [ ] Locked users cannot access system
- [ ] Users can perform allowed actions
- [ ] Users cannot perform restricted actions
- [ ] Permissions are enforced consistently
- [ ] State updates reflect permissions

---

### 💡 Best Practices for Verification

1. **Multiple Assertions** - Verify multiple aspects of each scenario
2. **Explicit Waits** - Wait for elements before verification
3. **Clear Messages** - Use descriptive assertion messages
4. **State Validation** - Verify application state changes
5. **Negative Testing** - Test what should NOT work
6. **Role Comparison** - Compare behavior across user roles
7. **Session Testing** - Verify session behavior thoroughly

---



### Design Patterns

#### 1. Page Object Model (POM)
- Separates page structure from test logic
- Improves maintainability and reusability
- Each page has its own class with locators and methods

#### 2. Singleton Pattern
- Used in `DriverManager` for WebDriver instance management
- Ensures single driver instance per thread

#### 3. Factory Pattern
- Used in `DriverManager` for browser initialization
- Supports multiple browsers (Chrome, Firefox, Edge)

### Key Components

#### BasePage.java
- Common page operations (click, enter text, wait)
- Reusable across all page objects
- Centralized wait strategies

#### DriverManager.java
- WebDriver lifecycle management
- ThreadLocal for parallel execution support
- Automatic driver setup using WebDriverManager

#### ConfigReader.java
- Centralized configuration management
- Reads from `config.properties`
- Provides typed access to configuration values

#### TestData.java
- Test data provider
- Supports multiple user roles
- Includes invalid data for negative testing

### User Roles Available

| Role | Username | Description |
|------|----------|-------------|
| Standard User | `standard_user` | Normal user with full access |
| Locked Out User | `locked_out_user` | User locked out of system |
| Problem User | `problem_user` | User with UI/functionality issues |
| Performance Glitch User | `performance_glitch_user` | User with performance delays |

## 📊 Reporting

### TestNG Reports

After test execution, TestNG generates HTML reports:

```
test-output/
├── index.html              # Main report
├── emailable-report.html   # Email-friendly report
└── testng-results.xml      # XML results
```

Open `test-output/index.html` in a browser to view detailed results.

### Console Output

Tests provide detailed console output including:
- Test execution status
- Assertions
- Error messages
- Execution time

## 🎯 Best Practices Implemented

### 1. **Page Object Model**
- Clean separation of concerns
- Easy maintenance
- Reusable components

### 2. **Explicit Waits**
- Reliable element interactions
- Handles dynamic content
- Reduces flaky tests

### 3. **Configuration Management**
- External configuration file
- Easy environment switching
- No hardcoded values

### 4. **Test Independence**
- Each test is independent
- Fresh browser session per test
- No test dependencies

### 5. **Descriptive Naming**
- Clear test method names
- Meaningful assertions
- Comprehensive test descriptions

### 6. **Test Grouping**
- Organized by functionality
- Easy selective execution
- Better test management

### 7. **Error Handling**
- Proper exception handling
- Meaningful error messages
- Graceful failures

## 🔍 How to Extend

### Add New Page Object

1. Create new class in `pages` package
2. Extend `BasePage`
3. Define locators using `@FindBy`
4. Implement page-specific methods

```java
public class NewPage extends BasePage {
    @FindBy(id = "element-id")
    private WebElement element;
    
    public NewPage(WebDriver driver) {
        super(driver);
    }
    
    public void performAction() {
        clickElement(element);
    }
}
```

### Add New Test

1. Create test class in appropriate package
2. Extend `BaseTest`
3. Add `@Test` annotations
4. Use appropriate groups

```java
public class NewTests extends BaseTest {
    @Test(groups = {"smoke"})
    public void testNewFeature() {
        // Test implementation
    }
}
```

## 🐛 Troubleshooting

### Common Issues

#### 1. Driver Not Found
**Solution**: WebDriverManager handles this automatically. Ensure internet connection.

#### 2. Element Not Found
**Solution**: Increase wait times in `config.properties` or check locators.

#### 3. Tests Failing Randomly
**Solution**: Enable headless mode or increase explicit wait times.

#### 4. Browser Not Opening
**Solution**: Check browser installation and update WebDriverManager version.

## 📚 Learning Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/documentation-main.html)
- [Page Object Model](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager)

## 🤝 Contributing

Feel free to fork this project and submit pull requests for improvements!

## 📄 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

**M V Saran Kumar**
- GitHub: [@mvsaran](https://github.com/mvsaran)
- Project: Authentication & Authorization Testing Framework

---

## 🎓 Key Takeaways

This framework demonstrates:

✅ **Complete authentication testing** - Login, logout, session management  
✅ **Authorization testing** - Role-based access, permissions  
✅ **Security testing** - SQL injection, unauthorized access prevention  
✅ **Best practices** - POM, explicit waits, configuration management  
✅ **Real-world scenarios** - Multiple user roles, negative testing  
✅ **Maintainable code** - Clean architecture, reusable components  
✅ **Comprehensive coverage** - 20+ test scenarios  

---

**Happy Testing! 🚀**
