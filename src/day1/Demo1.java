package day1;

import org.openqa.selenium.edge.EdgeDriver;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		
		// Open the Browser
		EdgeDriver driver = new EdgeDriver();
		
		// Enter the URL
		driver.get("https://www.youtube.com");
		
		Thread.sleep(2000);
		
		// Maximize the window browser
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		System.out.println(driver.getTitle());
		
		// Maximize the window browser
		driver.manage().window().minimize();
		
		// Close the browser
		driver.close();

	}

}
