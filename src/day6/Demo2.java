package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// XPATH with Index

public class Demo2 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample3.html");
		
		driver.findElement(By.xpath("./html/body/a")).click();
		System.out.println("Page Title id : " + driver.getTitle());
		driver.navigate().back();
		
		driver.findElement(By.xpath("/html/body/a[1]")).click();
		System.out.println("Page Title id : " + driver.getTitle());
		driver.navigate().back();
		
		driver.findElement(By.xpath("/html/body/a[2]")).click();
		System.out.println("Page Title id : " + driver.getTitle());
		driver.navigate().back();
		
		driver.findElement(By.xpath("/html/body/a[0]")).click(); // selenium.NoSuchElementException
	}
	

}
