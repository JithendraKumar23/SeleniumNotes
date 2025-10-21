package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
	
	public static void goBack(WebDriver driver) throws InterruptedException
	{
		Thread.sleep(1000);
		driver.navigate().back();
		Thread.sleep(1000);
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample2.html");
		
		// Tag should be "a" & Attribute of the URL should be "href"
		driver.findElement(By.linkText("Google")).click();
		
		goBack(driver);
		
		driver.findElement(By.partialLinkText("Go")).click(); // If the LinkText is lengthy then we will go with this locators -> Ex : Inbox(23)
		
		goBack(driver);
		
		driver.findElement(By.partialLinkText("g")).click();
		
		goBack(driver);
		
		driver.findElement(By.partialLinkText("oo")).click();
	}
	
	

}
