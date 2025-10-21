package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {
//org.openqa.selenium.NoSuchElementException
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample2.html");

		WebElement e = driver.findElement(By.tagName("x"));
		
		e.click();
	}

}
