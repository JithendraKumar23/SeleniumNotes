package day22;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class BaseClass {
	
	@BeforeClass // will execute BEFORE METHOD
	public void openApp()
	{
		Reporter.log("@BeforeClass : Open App" , true);
	}
	
	@AfterClass // will execute AFTER METHOD
	public void closeApp()
	{
		Reporter.log("@AfterClass : Close App" , true);
	}
	
	@BeforeMethod // will execute BEFORE EVERY TEST method
	public void login()
	{
		Reporter.log("@BeforeMethod : Login" , true );
	}
	
	@AfterMethod // will execute AFTER EVERY TEST method
	public void logout()
	{
		Reporter.log("@AfterMethod : Logout" , true );
	}

}
