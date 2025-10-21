package day19;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class HomePage
{
	//declaration
	private WebElement logout;
	
	//initialization
	HomePage(WebDriver driver)
	{
		logout=driver.findElement(By.linkText("Logout"));
	}
	
	//utilization
	void clickLogout()
	{
		logout.click();
	}
}

public class Demo5 {

	public static void main(String[] args) {
		
			WebDriver driver=new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://pos.aksharatraining.in/pos/public/");
			driver.manage().window().maximize();
			
			LoginPage loginpage=new LoginPage(driver);
			loginpage.setUserName("admin");
			loginpage.setPassword("pointofsale");
			loginpage.clickGoButton();
		
			HomePage homepage=new HomePage(driver);
			homepage.clickLogout();
			
			driver.quit();
		}


}
