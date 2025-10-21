package Learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {

	static WebDriver driver;

	static String[] listOfVeg = { "Brocolli", "Cauliflower", "Cucumber", "Beetroot", "Carrot", "Walnuts" };

	
	  
	public static void addToCart10Times(String[] listOfVeg) throws InterruptedException 
	{
		for (int i = 1; i <= 10; i++) {
			WebElement el1 = driver.findElement(
					By.xpath("//h4[contains(text(),'" + listOfVeg[0] + "')]/following-sibling::div/button"));
			Thread.sleep(5000);
			el1.click();
		}
	}
	 

	public void addToCart(String[] listOfVeg) throws InterruptedException {
		for (int i = 0; i < listOfVeg.length; i++) {

			WebElement el1 = driver.findElement(
					By.xpath("//h4[contains(text(),'" + listOfVeg[i] + "')]/following-sibling::div/button"));
			Thread.sleep(3000);
			el1.click();
		}
	}

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		// Demo2.addToCart10Times(listOfVeg);

		Demo2 d2 = new Demo2();
		d2.addToCart(listOfVeg);

	}

}
