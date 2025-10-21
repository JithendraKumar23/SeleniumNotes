package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Demo3 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample4.html");
		
		driver.findElement(By.xpath("./html/body/input[1]")).sendKeys("Admin");
		
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("Test@123");
		
	}

}
