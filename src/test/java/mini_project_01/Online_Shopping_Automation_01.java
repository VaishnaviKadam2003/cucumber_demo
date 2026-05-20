package mini_project_01;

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

public class Online_Shopping_Automation_01{

	public static void main(String[] args) throws InterruptedException

{
 
//(1)  Launch browser(Edge)

		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
// (2) open url 

		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();

//(3) waiting

		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

//(4) close login popup

		WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(By.className("b3wTlE")));

		closePopup.click(); 

//(5) Search 

		WebElement search =wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));

		search.sendKeys("Home appliances");

		search.sendKeys(Keys.ENTER);

//(6) click the first product

		WebElement appliance1=driver.findElement(By.xpath("//div[@class='nZIRY7']/div[1]"));

		appliance1.click();

		Set<String> windowlist=driver.getWindowHandles();

		ArrayList<String> list= new ArrayList<>(windowlist);

	    driver.switchTo().window(list.get(1));

		Thread.sleep(5000);

		driver.findElement(By.xpath("//div[text()='Add to cart']")).click();

		driver.findElement(By.xpath("//a[@title='Cart']/parent::div")).click();

		Thread.sleep(5000);

		WebElement price1=driver.findElement(By.xpath("//div[@class='css-g5y9jx']/div[contains(@class,'r-adyw6z')]"));

		System.out.println("first product price ="+price1.getText());

//(7) Back to the main web page 

		Thread.sleep(5000);

		driver.close();

		driver.switchTo().window(list.get(0));

//(8) click the second product

		WebElement appliance2=driver.findElement(By.xpath("//div[@class='nZIRY7']/div[2]"));

		appliance2.click();

		Thread.sleep(3000);

		Set<String> windowlist1=driver.getWindowHandles();

		list= new ArrayList<>(windowlist1);

	    driver.switchTo().window(list.get(1));

		Thread.sleep(3000);

		driver.findElement(By.xpath("//div[text()='Add to cart']")).click();

		driver.findElement(By.xpath("//a[@title='Cart']/parent::div")).click();

		Thread.sleep(3000);

		WebElement price2=driver.findElement(By.xpath("//div[@class='css-g5y9jx']/div[contains(@class,'r-adyw6z')]"));

		System.out.println("Total price ="+price2.getText());
 
//(9) driver.close();

		driver.quit();

	}

}
 


 