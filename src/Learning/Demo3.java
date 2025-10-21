package Learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo3 {
	
	static WebDriver driver ;
	
	static String[] listOfItem = { "iphone X" , "Samsung Note 8" , "Nokia Edge" , "Blackberry" };
	
	public static void addToCart(String[] listOfItem) throws InterruptedException
	{
		for(int i = 0 ; i<=listOfItem.length-1 ; i++)
		{
			
			WebElement el1 = driver.findElement(By.xpath("//a[text()='"+listOfItem[i]+"']/../../following-sibling::div/button[@class='btn btn-info']"));
			Thread.sleep(3000);
			el1.click();
		}
	}

	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/shop");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		Demo3.addToCart(listOfItem);

	}

}
