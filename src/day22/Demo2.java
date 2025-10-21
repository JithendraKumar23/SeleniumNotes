package day22;

import org.testng.Reporter;
import org.testng.annotations.Test;

//Refer to " testng.xml "

public class Demo2 extends BaseClass
{
	@Test
	public void CreateUser()
	{
		Reporter.log("Create User" , true);
	}

}
