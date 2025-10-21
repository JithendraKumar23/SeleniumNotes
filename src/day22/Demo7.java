package day22;

import org.testng.Reporter;
import org.testng.annotations.Test;

//Refer to " testng3.xml "

public class Demo7 extends SuperClass {
	
	@Test
	public void test7A()
	{
		Reporter.log("Test7A Method" , true);
	}
	
	@Test
	public void test7B()
	{
		Reporter.log("Test7B Method" , true);
	}
}
