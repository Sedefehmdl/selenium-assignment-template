import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


public abstract class BaseTest {

    protected WebDriver driver;

    @Rule
    public org.junit.rules.TestName testName = new org.junit.rules.TestName();

    @Rule
    public org.junit.rules.TestWatcher screenshotOnFailure = new org.junit.rules.TestWatcher() {

        @Override
        protected void failed(Throwable e, org.junit.runner.Description description) {
            if (driver == null) return;

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName  = "build/reports/screenshots/"
                             + description.getMethodName()
                             + "_" + timestamp + ".png";

            try {
                File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

                new File("build/reports/screenshots").mkdirs();

                FileHandler.copy(screenshot, new File(fileName));
                System.out.println("Screenshot saved: " + fileName);

            } catch (IOException ex) {
                System.err.println("Could not save screenshot: " + ex.getMessage());
            }
        }
    };

    @Before
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.get(ConfigReader.get("base.url"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void loginWithDefaultUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
        loginPage.waitForLoginSuccess();
    }
}
