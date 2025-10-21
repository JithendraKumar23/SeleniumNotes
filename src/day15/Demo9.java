package day15;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo9 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample4.html");
		
		try {
		WebElement e = driver.findElement(By.tagName("output"));
		e.sendKeys("Hi");
		}
		catch (Exception e) {	
			e.printStackTrace(); // Print the Exception
		}
		
		List<WebElement> allTB = driver.findElements(By.tagName("output"));
		int count=allTB.size();
		System.out.println(count);//0
	}

}
