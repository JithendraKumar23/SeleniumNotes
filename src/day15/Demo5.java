package day15;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Demo5 {
//Notification popup-> below address bar, left side--> Allow and Block buttons
//In Selenium we cant handle notification popup- we only hide it
	
	public static void main(String[] args) throws InterruptedException {
		Thread.sleep(3000);	
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		Thread.sleep(3000);	
				
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://irctc.co.in/");
	}

}
