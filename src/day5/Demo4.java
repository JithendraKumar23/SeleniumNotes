package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// Css Selector Shortcuts
// 1. ID -> #
// 2. Class -> . DOT


public class Demo4 {
	public static void goBack(WebDriver driver) throws InterruptedException
	{
		Thread.sleep(1000);
		driver.navigate().back();
		Thread.sleep(1000);
	}
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample2.html");
		
		driver.findElement(By.cssSelector("a[id='a1']")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("a#a1")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("#a1")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("a[class='c1']")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("a.c1")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector(".c1")).click();
	}
}
