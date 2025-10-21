package day17;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo6 {
//login and check home page is displayed or not using element as ref
//logout and check login page is displayed or not using element as ref
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));// Selenium 4
		
		driver.get("https://opensource-demo.orangehrmlive.com/");

		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button")).click();
		
		try {
		
			driver.findElement(By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']"));
			System.out.println("Pass:Homepage is displayed");
			
			// If the login is successfull , then ONLY we have to to check the Logout element correct?
			
			driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
			driver.findElement(By.linkText("Logout")).click();
			
			try {
				
				driver.findElement(By.xpath("//button[text()=' Login ']"));
				System.out.println("Pass: Login is displayed");
				
			} catch (Exception e) {
				
				System.out.println("Fail:Login is NOT displayed");
				
			}
			
		} catch (Exception e) {
			
			System.out.println("Fail:Homepage is NOT displayed");
			
		}
	
		driver.quit();
	}
		
}

