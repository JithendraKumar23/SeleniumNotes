package day20;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

//NullPointerException - Initialization is mandatory
class MyPage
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

public class Demo3 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://pos.aksharatraining.in/pos/public/");
		MyPage page=new MyPage();
		page.setUN();

	}

}
