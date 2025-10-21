package day22;

import org.testng.Reporter;
import org.testng.annotations.Test;

//Refer to " testng1.xml "

public class Demo3 extends BaseClass
{
	@Test
	public void editUser()
	{
		Reporter.log("Edit User" , true);
	}
	
	@Test
	public void deleteUser()
	{
		Reporter.log("Delete User" , true);
	}

}
