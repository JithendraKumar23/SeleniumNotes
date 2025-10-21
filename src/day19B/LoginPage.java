package day19B;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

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
