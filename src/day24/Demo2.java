package day24;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo2 {

	WebDriver driver;
	@BeforeMethod
	public void m1()
	{
		driver=new ChromeDriver();
	}

	@Test
	public void testA()
	{
		driver.get("http://www.google.com");
		String actualTitle=driver.getTitle(); // Google
		String expectedTitle="google"; // TEST CASE will FAIL
		// If the case is failed , it will not executes the NEXT statement in the SAME TEST method
		// But, it will execute the code in the Next Method
		// EX : @AfterMethod will be executed
		Assert.assertEquals(actualTitle, expectedTitle); // Assert will Compare & Generate Report as PASS or FAIL
	}
	
	@AfterMethod
	public void m2()
	{
		driver.quit();
	}
}
