import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        int timeout = ConfigReader.getTimeout();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }


    protected WebElement waitForVisible(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    protected void waitAndClick(By locator) {
        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    protected void clearAndType(By locator, String text) {
        WebElement el = waitForVisible(locator);
        el.clear();
        el.sendKeys(text);
    }


    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    protected void scrollIntoView(By locator) {
        WebElement el = waitForVisible(locator);
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView(true);", el);
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    protected void waitForUrlContaining(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }
}
