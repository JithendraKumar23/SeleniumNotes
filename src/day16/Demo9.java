package day16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Demo9 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample13.html");
		
		WebElement listBox = driver.findElement(By.id("A2"));
		Select select=new Select(listBox);
		int count=select.getOptions().size();
		//select all
		for(int i=0;i<count;i++)
		{
			Thread.sleep(2000);
			select.selectByIndex(i);
		}
		
		Thread.sleep(2000);
		//deselect all without using deselectAll method
		
		for(int i=0;i<count;i++)
		{
			Thread.sleep(2000);
			select.deselectByIndex(i);
		}
		
	}

}
