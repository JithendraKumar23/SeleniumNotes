package day22;

import org.testng.Reporter;
import org.testng.annotations.Test;

//Refer to " testng3.xml "

public class Demo5 extends SuperClass {
	
	@Test
	public void test5()
	{
		Reporter.log("Test5 Method" , true);
	}
}
