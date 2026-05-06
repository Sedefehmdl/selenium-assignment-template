import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By userIcon = By.cssSelector("a#hrefUserIcon");
    private final By usernameField = By.cssSelector("input[name='username']");
    private final By passwordField = By.cssSelector("input[type='password']");
    private final By signInButton = By.cssSelector("button#sign_in_btn");
    private final By errorMessage = By.cssSelector(".login-error, [ng-show*='error'], .errorMessage");
    private final By loggedInUserLabel = By.cssSelector(
        "a#hrefUserIcon[class*='logged'], .user-logged, [ng-show='isLoggedIn']"
    );
    private final By signOutLink = By.cssSelector(
        "label[ng-click='signOut()'], label[ng-click*='signOut']"
    );

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginModal() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.cssSelector("div.loader")
        ));
        WebElement icon = waitForVisible(userIcon);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", icon);
        waitForVisible(usernameField);
    }

    public void enterUsername(String username) {
        clearAndType(usernameField, username);
    }

    public void enterPassword(String password) {
        clearAndType(passwordField, password);
    }

    public void clickSignIn() {
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        WebElement btn = waitForVisible(signInButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        System.out.println("Sign in button clicked");
    }

    public void loginAs(String username, String password) {
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickSignIn();
    }

    public boolean isLoggedIn() {
        try {
            java.util.List<WebElement> fields = driver.findElements(
                By.cssSelector("input[name='username']")
            );
            if (fields.isEmpty()) return true;
            return !fields.get(0).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoggedInUsername() {
        return getText(loggedInUserLabel);
    }

    public void logout() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('.PopUp, div.loader').forEach(el => el.style.display='none');"
            );
        } catch (Exception ignored) {}

        WebElement icon = waitForVisible(userIcon);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", icon);

        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}

        try {
            WebElement signOut = driver.findElement(signOutLink);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signOut);
        } catch (Exception e) {
            try {
                WebElement signOut = driver.findElement(
                    By.cssSelector("label[translate='Sign_out']")
                );
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signOut);
            } catch (Exception e2) {
                System.out.println("Sign out note: " + e2.getMessage());
            }
        }
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public void waitForLoginSuccess() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException ignored) {}
    }
}