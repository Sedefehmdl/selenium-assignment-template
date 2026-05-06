import org.openqa.selenium.*;

public class AccountPage extends BasePage {

    
    private final By myAccountLink = By.cssSelector(
        "a[href*='account'], a[href*='profile'], a[data-ng-click*='account']"
    );

    private final By firstNameField = By.cssSelector(
        "input[name='firstName'], input#firstName, input[placeholder*='First']"
    );

    private final By lastNameField = By.cssSelector(
        "input[name='lastName'], input#lastName, input[placeholder*='Last']"
    );

    private final By emailField = By.cssSelector(
        "input[name='email'], input[type='email'], input#email"
    );

    private final By phoneField = By.cssSelector(
        "input[name='phone'], input[type='tel'], input[placeholder*='phone' i]"
    );

    private final By saveButton = By.cssSelector(
        "button[type='submit'], input[type='submit'], button.save, button[data-ng-click*='save']"
    );

    private final By successMessage = By.cssSelector(
        ".success, .alert-success, [class*='success']"
    );


    public AccountPage(WebDriver driver) {
        super(driver);
    }


    public void goToMyAccount() {
        waitAndClick(myAccountLink);
    }

    public void enterFirstName(String firstName) {
        clearAndType(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        clearAndType(lastNameField, lastName);
    }

    public void enterEmail(String email) {
        clearAndType(emailField, email);
    }

    public void enterPhone(String phone) {
        clearAndType(phoneField, phone);
    }

    public void saveProfile() {
        scrollIntoView(saveButton);
        waitAndClick(saveButton);
    }

    public boolean isSuccessMessageDisplayed() {
        return !driver.findElements(successMessage).isEmpty();
    }
}
