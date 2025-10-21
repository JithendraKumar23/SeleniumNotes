package day19B;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// Valid LoginPage

public class Demo6 {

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
