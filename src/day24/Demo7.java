package day24;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Refering to testng9.xml

public class Demo7 {

	@BeforeMethod()
	public void login()
	{
		Reporter.log("login",true);
	}
	
	@AfterMethod()
	public void logout()
	{
		Reporter.log("logout",true);
	}
	
	@Test(groups = "user" , priority = 1)
	public void createUser()
	{
		Reporter.log("createUser",true);
	}
	
	@Test(groups = "user" , priority = 2)
	public void editUser()
	{
		Reporter.log("editUser",true);
	}
	
	@Test(groups = "user" , priority = 3)
	public void deleteUser()
	{
		Reporter.log("deleteUser",true);
	}
	
	@Test(groups = "product", priority = 4)
	public void createProduct()
	{
		Reporter.log("createProduct",true);
	}
	
	@Test(groups = "product" , priority = 5)
	public void editProduct()
	{
		Reporter.log("editProduct",true);
	}
	
	
	@Test(groups = "product" , priority = 6)
	public void deleteProduct()
	{
		Reporter.log("deleteProduct",true);
	}
	
	
	@Test(groups = "customer")
	public void createCustomer()
	{
		Reporter.log("createCustomer",true);
	}
	
	@Test(groups = "customer",enabled = false) // By Default Test will be "true"
	public void editCustomer()
	{
		Reporter.log("editCustomer",true);
	}
	
	
	@Test(groups = "customer")
	public void deleteCustomer()
	{
		Reporter.log("deleteCustomer",true);
	}
}
