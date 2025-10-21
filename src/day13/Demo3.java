package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample9.html?");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.id("A3")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("PageLink_5")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("DirectLink_13")).click();
		//write a java code to check if the file (user_datasheet.pdf)is present in downloads folder 
		
		
	}

}
