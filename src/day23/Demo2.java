package day23;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Demo2 {

	@Test
	public void testA() throws MalformedURLException
	{
		String OndemandURL="https://oauth-jeethu301095-a865b:35948f31-60b4-472e-981c-804155de7f92@ondemand.eu-central-1.saucelabs.com:443/wd/hub";
		
		//SauceLabs > Automated > PlatformConfigurator > Copy the code
		FirefoxOptions browserOptions = new FirefoxOptions();
		browserOptions.setPlatformName("Linux");
		browserOptions.setBrowserVersion("latest");
		Map<String, Object> sauceOptions = new HashMap<>();
		sauceOptions.put("name", "Test1");
		browserOptions.setCapability("sauce:options", sauceOptions);

		
		URL gridURL=new URL(OndemandURL);
		WebDriver driver=new RemoteWebDriver(gridURL, browserOptions);//open chrome browser in remote system
		
		driver.get("https://pos.aksharatraining.in/pos/public/");
		for(int i=1;i<=10;i++)
		{
		
			driver.findElement(By.name("username")).clear();
			driver.findElement(By.name("username")).sendKeys("admin");
		
		}
		driver.quit();
	}
}
