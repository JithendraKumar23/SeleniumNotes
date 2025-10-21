package day18;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo7 {
//verify whether page is loaded or not within 3s
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		Thread.sleep(1000);
		
		Duration pageLoad = driver.manage().timeouts().getPageLoadTimeout();
		System.out.println(pageLoad);// Default PageLoadTimeout is 5 Min
		
		Duration getScriptTimeout = driver.manage().timeouts().getScriptTimeout();
		System.out.println(getScriptTimeout); // Default wait is 30 Sec
				
		try 
		{
			driver.get("https://irctc.co.in/");	
			System.out.println("Page is loaded within 3s");
		}
		catch (Exception e) {
			System.out.println("Page is Not loaded even after 3s");
		}
		
		

	}

}
