package day16;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Demo4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/jeeth/OneDrive/Documents/Selenium%20Daily%20Class%20Files/HTML%20Pages%20for%20testing/sample12.html");
		WebElement listBox = driver.findElement(By.id("A1"));
		
		Select select=new Select(listBox);

		// Check the listbox is single select or Multi Select
		System.out.println(select.isMultiple());//false -- single select listbox
		
		
		//print the content of the list box
		List<WebElement> allOptions = select.getOptions();//return all the options present in the list box
		int count=allOptions.size();
		System.out.println(count);
		
		for(WebElement option:allOptions)
		{
			System.out.println(option.getText());
		}
		
		// Check the Content of the List without using looping Statements
		WebElement a = select.getWrappedElement();
		System.out.println(a.getText());
	}

}
