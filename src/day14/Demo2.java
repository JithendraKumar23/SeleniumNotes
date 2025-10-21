package day14;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));
		
		try {
			//driver.switchTo().frame(2);
			driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
			//driver.switchTo().defaultContent();
		}
		catch (Exception e)
		{
			System.out.println("No AD today");
		}
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[@data-cy='departureDate']")).click();
		
		Thread.sleep(1000);
		
		boolean dateSelected=false;
		
		for(int i=1;i<=11;i++)
		{	
			try 
			{
				//Thread.sleep(1000);
				WebElement date = driver.findElement(By.xpath("//div[text()='August 2025']/../..//p[text()='11']"));
				wait.until(ExpectedConditions.elementToBeClickable(date));
				//wait.until(ExpectedConditions.visibilityOf(date));
				date.click();
				dateSelected=true;
				break;
			}
			catch (Exception e) 
			{
				System.out.println("Date not found , hence clicking Next");
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
				Thread.sleep(1000);
			}
		}
	
		if(dateSelected)
		{
			System.out.println("Given date is selected");
		}
		else
		{
			System.out.println("Unable to selected the date, please check");
		}		
	}
}
