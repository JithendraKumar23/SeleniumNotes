package day1;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//how to run JS using selenium in the browser?
public class Demo7 {

	public static void main(String[] args) throws InterruptedException, IOException {
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://aksharatraining.com/");
		driver.manage().window().maximize();
		Actions actions=new Actions(driver);
		
		for(int i=1;i<=5;i++)
		{
			actions.scrollByAmount(0, 500).perform();
			Thread.sleep(1000);
		}	
		
		
		WebElement element = driver.findElement(By.xpath("//h5[text()='Apps Download']"));
		actions.scrollToElement(element).perform();
		
	}

}
