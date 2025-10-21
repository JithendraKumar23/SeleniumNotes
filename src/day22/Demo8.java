package day22;

import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//Refer to " testng5.xml "

public class Demo8 {
	
	// If we run the Demo8 class, we will get the TestNGException ( We can not run this class directly )
	// Here we are excepting the parameter
	// But, the parameter is present in the XML file
	// if we run the testng5.xml file , we will get the output
	
	// So, if we need to print the value from this class, we should define the value in THIS class itself
	
	@Parameters("city")
	
	@Test
	public void test8(String city)
	{
		Reporter.log("Test8 : " + city , true);
	}
}
