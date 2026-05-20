package mini_project_PFM;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.Set;

public class FlipkartPage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Locators using Page Factory ---
    @FindBy(className = "b3wTlE")
    private WebElement closePopupBtn;

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(xpath = "//div[@class='nZIRY7']/div[1]")
    private WebElement firstProduct;

    @FindBy(xpath = "//div[@class='nZIRY7']/div[2]")
    private WebElement secondProduct;

    @FindBy(xpath = "//div[text()='Add to cart']")
    private WebElement addToCartBtn;

    @FindBy(xpath = "//a[@title='Cart']/parent::div")
    private WebElement cartIcon;

    @FindBy(xpath = "//div[@class='css-g5y9jx']/div[contains(@class,'r-adyw6z')]")
    private WebElement priceLabel;

    // Constructor
    public FlipkartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        // This line initializes the @FindBy elements
        PageFactory.initElements(driver, this);
    }

    // --- Action Methods ---
    public void closeLoginPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closePopupBtn)).click();
        } catch (Exception e) {
            System.out.println("Popup not present.");
        }
    }

    public void searchFor(String product) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.sendKeys(product, Keys.ENTER);
    }

    public void clickProduct(int index) {
        if (index == 1) {
            wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(secondProduct)).click();
        }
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

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public String getCartPrice() {
        wait.until(ExpectedConditions.visibilityOf(priceLabel));
        return priceLabel.getText();
    }

    public void switchToNewWindow(String parent) {
        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
            }
        }
    }
}