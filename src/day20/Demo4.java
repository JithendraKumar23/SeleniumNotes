package day20;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//NullPointerException - Initialization is mandatory
class MyPage1
{
	//declaration
	@FindBy(id="input-username")
	private WebElement unTB;
	
	//utilization
	void setUN() 
	{
		unTB.sendKeys("admin");
	}
}

public class Demo4 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://pos.aksharatraining.in/pos/public/");
		
		//Initialization
		MyPage1 page=new MyPage1();
		PageFactory.initElements(driver, page);
		
		page.setUN();

	}

}
