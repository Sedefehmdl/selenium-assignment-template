import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class ProductPage extends BasePage {


    private final By sortDropdown = By.xpath(
        "//select[.//option[contains(text(),'Price') or contains(text(),'price')]]"
    );

    private final By firstProductLink = By.xpath(
        "(//*[contains(@class,'product') or contains(@class,'item-product')]//a)[1]"
    );

    private final By productName = By.cssSelector("h1.product-name, h1.title, .product-title");

    private final By addToCartButton = By.cssSelector(
        "button[data-ng-click*='addToCart'], button.add-to-cart, input[value='ADD TO CART']"
    );

    private final By quantityInput = By.cssSelector("input[name='quantity'], input.quantity");

    private final By colorRadioButtons = By.cssSelector("input[type='radio']");


    public ProductPage(WebDriver driver) {
        super(driver);
    }


    /**
     
     * @param visibleText e.g. "Price - Low to High"
     */
    public void sortProductsBy(String visibleText) {
        WebElement dropdown = waitForVisible(sortDropdown);
        new Select(dropdown).selectByVisibleText(visibleText);
    }

    
    public void openFirstProduct() {
        scrollIntoView(firstProductLink);   
        waitAndClick(firstProductLink);
        waitForVisible(productName);        
    }

    public String getProductName() {
        return getText(productName);
    }

    public void setQuantity(int quantity) {
        clearAndType(quantityInput, String.valueOf(quantity));
    }

    public void selectFirstColorOption() {
        java.util.List<WebElement> radios = driver.findElements(colorRadioButtons);
        if (!radios.isEmpty()) {
            ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", radios.get(0));
        }
    }

    
    public void addToCart() {
        scrollIntoView(addToCartButton);
        waitAndClick(addToCartButton);
    }
}
