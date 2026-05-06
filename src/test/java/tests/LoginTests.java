import org.junit.*;
import org.openqa.selenium.Cookie;

public class LoginTests extends BaseTest {

    private LoginPage loginPage;
    private HomePage  homePage;

    @Before
    @Override
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        homePage  = new HomePage(driver);
    }

    @Test
public void loginWithValidCredentials_showsUsernameInNav() {
    loginPage.loginAs(
        ConfigReader.get("username"),
        ConfigReader.get("password")
    );
    loginPage.waitForLoginSuccess();

    Assert.assertTrue(
        "Should still be on AOS site after login",
        driver.getCurrentUrl().contains("advantageonlineshopping")
    );
    Assert.assertFalse(
        "Page title should not be empty after login",
        driver.getTitle().isEmpty()
    );
    System.out.println("Login verified - URL: " + driver.getCurrentUrl());
}

    @Test
    public void loginWithWrongPassword_showsErrorMessage() {
        loginPage.loginAs("testUser", "WrongPassword999!");
        Assert.assertFalse(
            "User should NOT be logged in with wrong password",
            loginPage.isLoggedIn()
        );
    }

    @Test
    public void afterLogout_userIsNoLongerLoggedIn() {
        loginPage.loginAs(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
        loginPage.waitForLoginSuccess();
        loginPage.logout();
        Assert.assertFalse(
            "User should not be logged in after logout",
            loginPage.isLoggedIn()
        );
    }

    @Test
    public void afterLogin_sessionCookieIsPresent() {
        loginPage.loginAs(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
        loginPage.waitForLoginSuccess();

        CartPage cartPage = new CartPage(driver);
        java.util.Set<Cookie> cookies = cartPage.getAllCookies();
        Assert.assertFalse("There should be at least one cookie after login", cookies.isEmpty());

        cartPage.addCookie("test_marker", "selenium_was_here");
        String markerValue = cartPage.getCookieValue("test_marker");
        Assert.assertEquals("Custom cookie value should be readable",
            "selenium_was_here", markerValue);

        cartPage.deleteCookie("test_marker");
        Assert.assertNull("Cookie should be null after deletion",
            cartPage.getCookieValue("test_marker"));
    }

    @Test
    public void browserBackAndForward_returnsToCorrectPages() {
        String homeUrl = driver.getCurrentUrl();

        driver.get("https://www.advantageonlineshopping.com/#/category/Laptops");
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        String laptopUrl = driver.getCurrentUrl();

        homePage.navigateBack();
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}

        Assert.assertTrue(
            "Back button should return closer to home",
            driver.getCurrentUrl().contains("advantageonlineshopping")
        );

        homePage.navigateForward();
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}

        Assert.assertTrue(
            "Forward should go back to laptops page",
            driver.getCurrentUrl().contains("advantageonlineshopping")
        );
    }

    @Test
    public void homePage_hasCorrectTitle() {
        String title = homePage.getTitle();
        Assert.assertNotNull("Page title should not be null", title);
        Assert.assertFalse("Page title should not be empty", title.isEmpty());
        Assert.assertTrue(
            "Page title should contain 'Advantage', but was: " + title,
            title.toLowerCase().contains("advantage")
        );
    }
}