package day21;

import org.testng.Reporter;
import org.testng.annotations.Test;

// Method will be executed in the ascending order

public class Demo3 {

//  Variable is not allowed
//  Constant is allowed
	
//	final int i = 3;
//	public void dummyUser()
//	@Test(priority = i)
//	{
//		Reporter.log("Dummy User",true);
//	}
	
	@Test(priority = 3)
	public void deleteUser()
	{
		Reporter.log("Delete User",true);
		
	}
	
	@Test(priority = -2) // Negetive Priority will be allowed
	public void registerUser()
	{
		Reporter.log("Register User",true);
		
	}

	@Test // Default Priority will be " 0 "
	public void editUser()
	{
		Reporter.log("Edit User",true);
		
	}

	
	
}
