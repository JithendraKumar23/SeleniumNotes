package day22;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

// Ex for PARELLEL EXECUTION in the local system

// This code will accept the input from testng8.XML file

// We should run the test from XML file
// We can not run this program directly

public class Demo11 {
	
	@Parameters("Browser")
	
	@Test
	public void test11(String browserName) throws InterruptedException
	{
		WebDriver driver;
		
		if(browserName.equals("Chrome"))
		{
			driver = new ChromeDriver();
		}
		else
		{
			driver = new EdgeDriver();
			Point position = new Point(600, 20);
			driver.manage().window().setPosition(position );
		}
		
		driver.get("https://pos.aksharatraining.in/pos/public/");

	    driver.findElement(By.id("input-username")).sendKeys("Admin");
		driver.findElement(By.id("input-password")).sendKeys("pointofsale");
		Thread.sleep(3000);
		driver.findElement(By.name("login-button")).click();
		Thread.sleep(3000);
		driver.quit();
		
	}

}
