import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.Arrays;
import java.util.List;

public class HomePage extends BasePage {

    private final By logo = By.cssSelector("a[ng-click='go_up()']");

    private final By searchInput = By.cssSelector("input#autoComplete");

    private final By heroBannerText = By.xpath(
        "//*[contains(@class,'slogan') or contains(@class,'banner') or contains(@class,'home-page-slider')]"
    );

    private final By navCategoryLinks = By.xpath(
        "//a[contains(@class,'menu') and contains(@class,'navLinks') and @ng-click]"
    );

    private final By tabletsNavLink = By.xpath(
        "//a[contains(@class,'navLinks') and contains(@ng-click,'Tablet')]"
    );

    private final By subMenuVisible = By.cssSelector(
        ".sub-cat-link, .sub-menu a, [ng-repeat*='subcategory'] a, [class*='sub'] a"
    );

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToHomePage() {
        driver.get(ConfigReader.get("base.url"));
        try {
            waitForVisible(logo);
        } catch (Exception e) {

        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isHeroTextVisible() {
        try {
            return waitForVisible(heroBannerText).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void searchFor(String query) {
        WebElement input = waitForVisible(searchInput);
        input.clear();
        input.sendKeys(query);
        input.sendKeys(Keys.ENTER);
    }

    public List<String> getCategoryUrls() {
        String base = "https://www.advantageonlineshopping.com/#/";
        return Arrays.asList(
            base + "category/Laptops",
            base + "category/Tablets",
            base + "category/Mice",
            base + "category/Headphones",
            base + "category/Speakers"
        );
    }

    public boolean hoverOverTabletsAndCheckSubmenu() {
        try {
            WebElement tabletLink = waitForVisible(tabletsNavLink);
            new Actions(driver)
                .moveToElement(tabletLink)
                .perform();

            Thread.sleep(1000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(subMenuVisible));
            return true;
        } catch (Exception e) {
            System.out.println("Hover submenu note: " + e.getMessage());
            return false;
        }
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void navigateForward() {
        driver.navigate().forward();
    }
}
