package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo4 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample8.html");
		
		
		// isEnabled() will be used in the Fields ( Text Field , Search Field )
		Thread.sleep(1000);
		boolean s1 = driver.findElement(By.id("A1")).isEnabled();
		System.out.println(s1);//true--> element is enabled
		
		boolean s2 = driver.findElement(By.id("A4")).isEnabled();
		System.out.println(s2);//false--> element id disabled
		Thread.sleep(1000);
		
		
		//isSelected(); is Used in Check box, radio button, option in list box 
		boolean s3 = driver.findElement(By.id("A5")).isSelected();
		System.out.println(s3);//true --> check box is selected
		
		boolean s4 = driver.findElement(By.id("A6")).isSelected();
		System.out.println(s4);//false --> check box is not selected
		
		
		// isDisplayed(); is to check the button/field is visbile or not in the UI
		boolean s5 = driver.findElement(By.id("A1")).isDisplayed();
		System.out.println(s5);//true---> element is displayed
		
		boolean s6 = driver.findElement(By.id("A3")).isDisplayed();
		System.out.println(s6);//false---> element is NOT displayed
		
		driver.quit();
	}
}
