package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample8.html");
		
		//Special Button " Submit "
		// HTML : <input id="A8" type="submit">
		Thread.sleep(1000);
		driver.findElement(By.id("A8")).submit();

		Thread.sleep(1000);
		driver.findElement(By.id("A8")).click();
		
		// Normal button " OK "
		// HTML : <input id="A7" type="button" value="OK">
		Thread.sleep(1000);
		driver.findElement(By.id("A7")).submit();

	}

}
