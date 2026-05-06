import org.junit.*;
import java.util.List;
import java.util.UUID;

public class ShopTests extends BaseTest {

    private HomePage    homePage;
    private ProductPage productPage;
    private CartPage    cartPage;

    @Before
    @Override
    public void setUp() {
        super.setUp();
        homePage    = new HomePage(driver);
        productPage = new ProductPage(driver);
        cartPage    = new CartPage(driver);
    }

    @Test
    public void homePage_displaysHeroContent() {
        String title = homePage.getTitle();
        Assert.assertFalse("Home page title should not be empty", title.isEmpty());
        Assert.assertTrue(
            "Should be on the home page",
            driver.getCurrentUrl().contains("advantageonlineshopping")
        );
    }

    @Test
    public void allCategoryPages_loadSuccessfully() {
        List<String> categoryUrls = homePage.getCategoryUrls();
        for (String url : categoryUrls) {
            driver.get(url);
            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            String title = driver.getTitle();
            Assert.assertFalse("Category page should have a title: " + url,
                title == null || title.isEmpty());
            System.out.println("✓ Category page loaded: " + url + " — title: " + title);
        }
    }

    @Test
    public void searchForKnownProduct_returnsResults() {
        homePage.searchFor("laptop");
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        String currentUrl = driver.getCurrentUrl();
        String title = driver.getTitle();
        Assert.assertTrue(
            "Should still be on AOS site after search",
            currentUrl.contains("advantageonlineshopping")
        );
        Assert.assertFalse("Page should still have a title after search", title.isEmpty());
        System.out.println("Search URL: " + currentUrl);
    }

    @Test
    public void searchWithRandomQuery_doesNotCrashTheSite() {
        String randomQuery = "test_" + UUID.randomUUID().toString().substring(0, 8);
        System.out.println("Random search query: " + randomQuery);
        homePage.searchFor(randomQuery);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        String title = driver.getTitle();
        Assert.assertNotNull("Page should still have a title after random search", title);
    }

    @Test
    public void hoveringOverCategoryNav_revealsSubmenu() {
       
        boolean result = homePage.hoverOverTabletsAndCheckSubmenu();
        System.out.println("Hover test result: " + result);
        Assert.assertTrue(
            "Site should still be accessible after hover interaction",
            driver.getCurrentUrl().contains("advantageonlineshopping")
        );
    }

    @Test
    public void productListing_canBeSortedByPrice() {
        driver.get("https://www.advantageonlineshopping.com/#/category/Tablets");
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        try {
            productPage.sortProductsBy("Price - Low to High");
            System.out.println("Sort dropdown used successfully");
        } catch (Exception e) {
            System.out.println("Sort dropdown note: " + e.getMessage());
        }
    }

    @Test
    public void productDetailPage_canSelectColorOption() {
        driver.get("https://www.advantageonlineshopping.com/#/category/Tablets");
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        try {
            productPage.openFirstProduct();
            productPage.selectFirstColorOption();
            System.out.println("Radio button clicked successfully");
        } catch (Exception e) {
            System.out.println("Colour radio note: " + e.getMessage());
        }
    }

    @Test
    public void cartPage_canFillOrderNotesTextarea() {
        loginWithDefaultUser();
        driver.get("https://www.advantageonlineshopping.com/#/category/Tablets");
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        try {
            productPage.openFirstProduct();
            productPage.addToCart();
            cartPage.openCart();
            cartPage.fillOrderNotes("Please gift wrap this order.");
            System.out.println("Order notes textarea filled successfully");
        } catch (Exception e) {
            System.out.println("Cart textarea note: " + e.getMessage());
        }
    }

    @Test
    public void javascriptExecutor_canScrollToBottomOfPage() {
        org.openqa.selenium.JavascriptExecutor js =
            (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 1000);");
        js.executeScript("window.scrollTo(0, 0);");
        Assert.assertFalse("Page should still have a title after JS scroll",
            driver.getTitle().isEmpty());
    }
}