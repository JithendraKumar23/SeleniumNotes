package day15;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// Switching between the TAB

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();	
		String parent=driver.getWindowHandle();
		driver.get("https://opensource-demo.orangehrmlive.com");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		Thread.sleep(2000);
		Set<String> allWHS = driver.getWindowHandles();
		Thread.sleep(3000);
		allWHS.remove(parent); // Control will goes to the Second Tab , Unable to remove the first tab
		
		for(String wh:allWHS)
		{
			driver.switchTo().window(wh);
		}

		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Contact Sales']")).click();
		
		Thread.sleep(2000);
		driver.close(); // Close the Child Tab

	}

}
