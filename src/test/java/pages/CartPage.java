import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    
    private final By cartIcon = By.cssSelector("a[href='#/shoppingCart'], .cart-icon a");

    private final By cartItems = By.cssSelector(".product-name, tr.cart_item, .cart-item");

    private final By emptyCartMessage = By.cssSelector(
        ".empty, p.empty-cart, [data-ng-if*='empty']"
    );

    private final By quantityInputInCart = By.cssSelector(
        "input.quantity, td.cart_quantity input"
    );

    private final By checkoutButton = By.cssSelector(
        "a[href*='checkout'], button.checkout, .proceed-to-checkout"
    );

    private final By orderNotesTextarea = By.cssSelector(
        "textarea, textarea[name='comment'], textarea[placeholder]"
    );



    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        waitAndClick(cartIcon);
        waitForUrlContaining("shoppingCart");
    }

    public boolean hasItems() {
        return !driver.findElements(cartItems).isEmpty();
    }

    public boolean isEmpty() {
        return !driver.findElements(emptyCartMessage).isEmpty();
    }


    public void updateQuantity(int newQuantity) {
        clearAndType(quantityInputInCart, String.valueOf(newQuantity));
    }

    public void fillOrderNotes(String notes) {
        WebElement textarea = waitForVisible(orderNotesTextarea);
        textarea.clear();
        textarea.sendKeys(notes);
    }

    public String getOrderNotesText() {
        return waitForVisible(orderNotesTextarea).getAttribute("value");
    }

    public void proceedToCheckout() {
        waitAndClick(checkoutButton);
    }

    public String getCookieValue(String name) {
        Cookie cookie = driver.manage().getCookieNamed(name);
        return (cookie != null) ? cookie.getValue() : null;
    }

    public void addCookie(String name, String value) {
        driver.manage().addCookie(new Cookie(name, value));
    }

    public void deleteCookie(String name) {
        driver.manage().deleteCookieNamed(name);
    }

    public java.util.Set<Cookie> getAllCookies() {
        return driver.manage().getCookies();
    }
}
