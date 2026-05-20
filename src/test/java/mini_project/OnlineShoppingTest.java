package mini_project;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class OnlineShoppingTest {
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
		flipkart = new FlipkartPage(driver, wait);
	}

	@Test(priority = 1)
	public void testOpenApplication() {
		driver.get("https://www.flipkart.com");
		Assert.assertTrue(driver.getTitle().contains("Flipkart"), "Title mismatch!");
	}

	@Test(priority = 2)
	public void testSearchAndAddFirstProduct() {
		flipkart.closeLoginPopup();
		flipkart.searchProduct("Home appliances");
		parentWindow = driver.getWindowHandle();

		flipkart.clickProduct(1);
		flipkart.switchToChildWindow(parentWindow);
		flipkart.clickAddToCart();
		flipkart.goToCart();

		firstProductPrice = flipkart.getCartTotalPrice();
		System.out.println("First product price: " + firstProductPrice);

		driver.close();
		driver.switchTo().window(parentWindow);
	}

	@Test(priority = 3)
	public void testAddSecondProductAndValidate() {
		flipkart.clickProduct(2);
		flipkart.switchToChildWindow(parentWindow);
		flipkart.clickAddToCart();
		flipkart.goToCart();

		String totalAfterSecond = flipkart.getCartTotalPrice();
		System.out.println("Total price: " + totalAfterSecond);

		Assert.assertNotEquals(firstProductPrice, totalAfterSecond, "Price did not update!");
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}