package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo6 {

	public static void main(String[] args) throws InterruptedException {
		
		//open the browser
		WebDriver driver=new ChromeDriver();
		
		//enter url & maximize
		driver.get("https://pos.aksharatraining.in/pos/public/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//enter un
		driver.findElement(By.id("input-username")).sendKeys("admin");
		
		//enter pw
		driver.findElement(By.id("input-password")).sendKeys("pointofsale");
		
		//click on login button
		driver.findElement(By.name("login-button")).click();
	}

}
