package day12;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// Handling Alert PopUp using " driver.switchTo().alert() " Method

public class Demo7 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample9.html?");
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		driver.findElement(By.id("A1")).click();
		
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText()); // Get the Alert Message
		
		Thread.sleep(1000);
		alert.accept(); // Click on OK button
		
	   //alert.dismiss(); // Click on CANCEL button
		
	}

}
