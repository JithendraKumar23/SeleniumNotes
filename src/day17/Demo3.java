package day17;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Demo3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://pos.aksharatraining.in/pos/public/");

		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("pointofsale");
		driver.findElement(By.xpath("//button")).click();
		
		
		String url=driver.getCurrentUrl();
		if(url.contains("home"))
		{
			System.out.println("Pass:Homepage is displayed");
		}
		else
		{
			System.out.println("Fail:Homepage is NOT displayed");
		}

		driver.quit();
	}

}
