package Learning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo5 {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.flipkart.com/");
			WebElement searchField = driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
			searchField.sendKeys("washing machine");
			searchField.sendKeys(Keys.ENTER);

			List<WebElement> listOfWebElements = driver.findElements(By.xpath(
					"//div[@class='KzDlHZ']/following-sibling::div[@class='_5OesEi']//span[contains(text(),'Ratings')]"));

			List<WebElement> productNames = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));

			for (int i = 0; i < listOfWebElements.size(); i++)
				{
					Thread.sleep(1000);
					String ratings = listOfWebElements.get(i).getText();
					String[] splittedData = ratings.split(" ");
					String specialCharRemoved = splittedData[0].replaceAll(",", "");
					int value = Integer.parseInt(specialCharRemoved);

					if (value > 90000) {
						String productName = productNames.get(i).getText();
						System.out.println("productName : " + productName);
						System.out.println("Ratings : " + value);
						System.out.println("--------------------------------------------------");
					}
			}
	}
}
