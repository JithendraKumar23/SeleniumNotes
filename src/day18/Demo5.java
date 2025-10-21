package day18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo5 {
	
// Can we handle findElement without using- implicit wait/ explicit wait/Sleep/FluentWait?
// YES - custom wait using TRY Catch Block
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample14.html");

		driver.manage().window().maximize();
		
		for (int i = 0; i < 1000; i++)
		{
			try {
				WebElement clickMyButton = driver.findElement(By.id("myButton"));
				if (clickMyButton.isEnabled())
				{
					clickMyButton.click();
					System.out.println("Button is clicked");
					break;
				}
				else
				{
					System.out.println("Retry Count :" + i);
				}
				
			} catch (Exception e) {
				
			}
		}
	
	}
}
