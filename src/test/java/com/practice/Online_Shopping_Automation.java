package com.practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;
 
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
 
public class Online_Shopping_Automation {
 
    WebDriver driver;
    WebDriverWait wait;
    String parentWindow;
    String firstProductPrice;
    String totalPrice;
 
    // ===================== Test 1 =====================
    @BeforeClass
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
 
    // ===================== Test 2 =====================
    @Test(priority = 1)
    public void openApplication() {
        driver.get("https://www.flipkart.com");
        Assert.assertTrue(driver.getTitle().contains("Flipkart"),"Flipkart home page not loaded");
    }
 
    // ===================== Test 3 =====================
    @Test(priority = 2)
    public void searchHomeAppliances() {
        WebElement closePopup = wait.until(
                ExpectedConditions.elementToBeClickable(By.className("b3wTlE")));
        closePopup.click();
 
        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q")));
        search.sendKeys("Home appliances", Keys.ENTER);
 
        parentWindow = driver.getWindowHandle();
    }
 
    // ===================== Test 4 =====================
    @Test(priority = 3)
    public void addFirstProductToCart() {
 
        WebElement firstProduct = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@class='nZIRY7']/div[1]")));
        firstProduct.click();
 
        switchToNewWindow();
 
        clickAddToCart();
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@title='Cart']/parent::div"))).click();
 
        WebElement price1 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='css-g5y9jx']/div[contains(@class,'r-adyw6z')]")));
 
        firstProductPrice = price1.getText();
        System.out.println("First product price = " + firstProductPrice);
 
        driver.close();
        driver.switchTo().window(parentWindow);
    }
 
    // ===================== Test 5 =====================
    @Test(priority = 4)
    public void addSecondProductAndValidateTotal() {
 
        WebElement secondProduct = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@class='nZIRY7']/div[2]")));
        secondProduct.click();
 
        switchToNewWindow();
 
        clickAddToCart();
 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@title='Cart']/parent::div"))).click();
 
        WebElement price2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='css-g5y9jx']/div[contains(@class,'r-adyw6z')]")));
 
        totalPrice = price2.getText();
        System.out.println("Total price after second product = " + totalPrice);
 
        Assert.assertNotEquals(firstProductPrice, totalPrice,
                "Total price not updated correctly");
    }
 
    // ===================== Helper Methods =====================
    public void switchToNewWindow() {
        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
            }
        }
    }
 
    public void clickAddToCart() {
        for (int i = 0; i < 3; i++) {
            try {
                WebElement addToCart = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//div[text()='Add to cart']")));
                addToCart.click();
                break;
            } catch (Exception e) {
                System.out.println("Retrying Add to Cart...");
            }
        }
    }
 
    // ===================== Test 6 =====================
    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}
 