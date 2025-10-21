package day22;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Refer to " testng.xml "

public class Demo1 {
	
	@BeforeClass // will execute BEFORE METHOD
	public void openApp()
	{
		Reporter.log("Open App" , true);
	}
	
	@AfterClass // will execute AFTER METHOD
	public void closeApp()
	{
		Reporter.log("close App" , true);
	}
	
	@BeforeMethod // will execute BEFORE EVERY TEST method
	public void login()
	{
		Reporter.log("Login" , true );
	}
	
	@AfterMethod // will execute AFTER EVERY TEST method
	public void logout()
	{
		Reporter.log("logout" , true );
	}
		
	@Test
	public void createCustomer() 
	{
			Reporter.log("Create User" , true);
	}
	
	@Test
	public void deleteCustomer()
	{
		Reporter.log("Delete User" , true);
	}

}
