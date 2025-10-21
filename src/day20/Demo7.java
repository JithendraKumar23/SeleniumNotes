package day20;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

class Sample1
{
	@FindBy(id="A1")
	private WebElement submit;
	
	Sample1(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	void clickSubmit()
	{
		submit.click();
	}
	
	void handelAlert(WebDriver driver)
	{
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		alert.accept();
	}
}

public class Demo7 {
    //How do u handle alert pop-up in POM
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample9.html");
		
		Sample1 s=new Sample1(driver);
		s.clickSubmit();
		
		s.handelAlert(driver);
	
		driver.quit();
	}

}
