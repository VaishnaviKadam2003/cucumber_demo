																								package mini_project;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartPage {
	WebDriver driver;
	WebDriverWait wait;

	// Locators
	By closePopupBtn = By.className("b3wTlE");
	By searchBox = By.name("q");
	By firstProductLoc = By.xpath("//div[@class='nZIRY7']/div[1]");
	By secondProductLoc = By.xpath("//div[@class='nZIRY7']/div[2]");
	By addToCartBtn = By.xpath("//div[text()='Add to cart']");
	By cartIcon = By.xpath("//a[@title='Cart']/parent::div");
	By priceLabel = By.xpath("//div[@class='css-g5y9jx']/div[contains(@class,'r-adyw6z')]");

	public FlipkartPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}

	public void closeLoginPopup() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(closePopupBtn)).click();
		} catch (Exception e) {
			System.out.println("Popup not displayed, proceeding...");
		}
	}

	public void searchProduct(String product) {
		WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
		search.sendKeys(product, Keys.ENTER);
	}

	public void clickProduct(int index) {
		By locator = (index == 1) ? firstProductLoc : secondProductLoc;
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	public void clickAddToCart() {
		for (int i = 0; i < 3; i++) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
				break;
			} catch (Exception e) {
				System.out.println("Retrying Add to Cart...");
			}
		}
	}

	public void goToCart() {
		wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
	}

	public String getCartTotalPrice() {
		WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(priceLabel));
		return price.getText();
	}

	public void switchToChildWindow(String parentWindow) {
		Set<String> windows = driver.getWindowHandles();
		for (String win : windows) {
			if (!win.equals(parentWindow)) {
				driver.switchTo().window(win);
			}
		}
	}
}