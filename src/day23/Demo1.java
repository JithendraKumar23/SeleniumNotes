package day23;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Demo1 {

	@Test
	public void testA() throws MalformedURLException
	{
		//Account > User Settings > Ondemand URL
		String OndemandURL="https://oauth-jeethu301095-a865b:35948f31-60b4-472e-981c-804155de7f92@ondemand.eu-central-1.saucelabs.com:443/wd/hub";
		
//		WebDriver driver=new ChromeDriver();//open chrome browser in local system
		
		URL gridURL=new URL(OndemandURL);
		ChromeOptions options=new ChromeOptions();
		
		WebDriver driver=new RemoteWebDriver(gridURL, options);//open chrome browser in remote system
		
		driver.get("https://pos.aksharatraining.in/pos/public/");
		for(int i=1;i<=5;i++)
		{
			driver.findElement(By.name("username")).clear();
			driver.findElement(By.name("username")).sendKeys("admin");
		
		}
		
		driver.quit();
	}
}
