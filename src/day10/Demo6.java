package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo6 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		//Get the value present in the text box
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample8.html");
		String v = driver.findElement(By.id("A1")).getAttribute("value");
		System.out.println(v);
		
		 WebElement v1 = driver.findElement(By.id("A1"));
		 v1.sendKeys(Keys.CONTROL+"a");
		
		

	}

}
