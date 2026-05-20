package mini_project_PFM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class Online_Shopping_Automation {
    WebDriver driver;
    WebDriverWait wait;
    FlipkartPage flipkart;
    String parentWindow;
    String firstProductPrice;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Initialize the Page Object
        flipkart = new FlipkartPage(driver, wait);
    }

    @Test(priority = 1)
    public void openApplication() {
        driver.get("https://www.flipkart.com");
        Assert.assertTrue(driver.getTitle().contains("Flipkart"), "Page title mismatch");
    }

    @Test(priority = 2)
    public void searchProducts() {
        flipkart.closeLoginPopup();
        flipkart.searchFor("Home appliances");
        parentWindow = driver.getWindowHandle();
    }

    @Test(priority = 3)
    public void addFirstItem() {
        flipkart.clickProduct(1);
        flipkart.switchToNewWindow(parentWindow);
        flipkart.clickAddToCart();
        flipkart.openCart();
        
        firstProductPrice = flipkart.getCartPrice();
        System.out.println("First Product Price: " + firstProductPrice);
        
        driver.close();
        driver.switchTo().window(parentWindow);
    }

    @Test(priority = 4)
    public void addSecondItemAndVerify() {
        flipkart.clickProduct(2);
        flipkart.switchToNewWindow(parentWindow);
        flipkart.clickAddToCart();
        flipkart.openCart();
        
        String totalPrice = flipkart.getCartPrice();
        System.out.println("Total Price: " + totalPrice);
        
        Assert.assertNotEquals(firstProductPrice, totalPrice, "Cart total did not update!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}