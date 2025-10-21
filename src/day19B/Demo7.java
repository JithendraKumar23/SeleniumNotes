package day19B;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// IN-VALID LoginPage

public class Demo7 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://pos.aksharatraining.in/pos/public/");
		driver.manage().window().maximize();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.setUserName("admin123");
		loginpage.setPassword("pointofsale123");
		loginpage.clickGoButton();
	
		HomePage homepage=new HomePage(driver);
		homepage.clickLogout();
		
		driver.quit();

	}

}
