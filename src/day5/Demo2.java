package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// CSS Selector
// We will go with this when tagname , id , name , classname , linktext , partialLinkText locators is not present

public class Demo2 {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample4.html");
		
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("Jithe");
		
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Admin@123");
		
	}
	
	

}
