package day22;

import org.testng.Reporter;
import org.testng.annotations.Test;

//Refer to " testng3.xml "

public class Demo6 extends SuperClass {
	
	@Test
	public void test6()
	{
		Reporter.log("Test6 Method" , true);
	}
}
