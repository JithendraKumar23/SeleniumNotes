package day13;

import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample9.html?");
		driver.manage().window().maximize();

		Thread.sleep(1000);
		File file = new File("./CV/MYCV.docx");
		String getabsolutepath = file.getAbsolutePath();
		System.out.println(getabsolutepath);
		driver.findElement(By.id("A2")).sendKeys(getabsolutepath);

	}


}
