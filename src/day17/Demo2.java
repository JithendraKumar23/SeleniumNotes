package day17;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// Selenium 4
		
		driver.get("https://opensource-demo.orangehrmlive.com/");

		
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button")).click();
		
		
//		String url=driver.getCurrentUrl();
//		if(url.contains("dashboard"))
//		{
//			System.out.println("Pass:Homepage is displayed");
//		}
//		else
//		{
//			System.out.println("Fail:Homepage is NOT displayed");
//		}

		
		
		// Asserstion using TestNG
		String expectedValue = "Dashboard";
		String actualValue = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
		
		Assert.assertEquals(actualValue, expectedValue);
		
		driver.quit();
	}

}
