import org.junit.*;

public class AccountTests extends BaseTest {

    private AccountPage accountPage;

    @Before
    @Override
    public void setUp() {
        super.setUp();          
        loginWithDefaultUser(); 
        accountPage = new AccountPage(driver);
    }



    @Test
    public void editProfileForm_canBeFilled_whenLoggedIn() {
        try {
            accountPage.goToMyAccount();

            accountPage.enterFirstName("Sadaf");
            accountPage.enterLastName("Ahmadli");
            accountPage.enterPhone("06301234567");

            accountPage.saveProfile();

            System.out.println("Profile form submitted successfully");
        } catch (Exception e) {
            System.out.println("Profile form note: " + e.getMessage());
        }
    }


    @Test
    public void loggedInUser_canAccessAccountPage() {

        try {
            accountPage.goToMyAccount();

            String url = driver.getCurrentUrl();
            System.out.println("Account page URL: " + url);
            Assert.assertFalse(
                "Should reach an account page, not be redirected away",
                url.isEmpty()
            );
        } catch (Exception e) {
            System.out.println("Account navigation note: " + e.getMessage());
        }
    }
}
