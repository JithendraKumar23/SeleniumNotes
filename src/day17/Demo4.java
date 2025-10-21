package day17;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo4 {
	
// Veriying the Home Page is displayed OR not by using the TITLE in the Home Page
// We can use the IF ELSE Condition
	
// Title of Login page : Open Source Point of Sale | OSPOS | Login
// Title of Home page : Open Source Point of Sale | Powered by OSPOS 3.3.7
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://pos.aksharatraining.in/pos/public/");
	
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("pointofsale");
		driver.findElement(By.xpath("//button")).click();
		
		String homePageTitle = driver.getTitle();
		
		if(homePageTitle.contains("Powered by OSPOS"))
		{
			System.out.println("Pass : Home Page Is Displayed");
		}
		else
		{
			System.out.println("Fail : Home Page is NOT Displayed");
		}
		
		driver.quit();
	}

}
