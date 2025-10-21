package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// We can use the " " in css selector ("a[id=\"a1\"]" - but we should use \ Forward slash here
// We can not use the TEXT  <a id="a1" name="n1" class="c1" title="click me" href="http://www.google.com">Google</a> in CSS SELECTOR
// Backward triversing 

public class Demo3 {
	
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
		
		driver.findElement(By.cssSelector("a[id=\"a1\"]")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("a[name='n1']")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("a[class='c1']")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("a[title='click me']")).click();
		
		goBack(driver);
		
		driver.findElement(By.cssSelector("a[href='http://www.google.com']")).click();

	}
	
	

}
