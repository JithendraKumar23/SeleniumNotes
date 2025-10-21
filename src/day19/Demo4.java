package day19;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class LoginPage
{
	//declaration
	private WebElement unTB;
	private WebElement pwd;
	private WebElement loginButton;
	
	//initialization
	LoginPage(WebDriver driver)
	{
		unTB = driver.findElement(By.id("input-username")); 
		pwd = driver.findElement(By.id("input-password")); 
		loginButton = driver.findElement(By.name("login-button")); 
	}
	
	//utilization
	void setUserName(String un)
	{
		unTB.sendKeys(un);
	}
	
	void setPassword(String pw) 
	{
		pwd.sendKeys(pw);
	}
	
	void clickGoButton() 
	{
		loginButton.click();
	}
}

public class Demo4 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://pos.aksharatraining.in/pos/public/");
		
		LoginPage page = new LoginPage(driver);
		page.setUserName("Admin");
		page.setPassword("pointofsale");
		page.clickGoButton();
		
	}

}
