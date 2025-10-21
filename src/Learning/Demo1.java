package Learning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.spicejet.com/");
		driver.manage().window().maximize();
	
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='round trip']")).click(); 
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='From']/following-sibling::div/input")).sendKeys("DEL");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@data-testid='to-testID-destination']//input[@autocapitalize='sentences']")).sendKeys("BLR");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='January ' and text()='2024']/../following-sibling::div[2]//div[text()='29']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='February ' and text()='2024']/../following-sibling::div[2]//div[text()='6']")).click();
				
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@data-testid='home-page-flight-cta']")).click();
	
	}

}
