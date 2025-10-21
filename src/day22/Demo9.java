package day22;

import org.testng.Reporter;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//Refer to " testng6.xml "

public class Demo9 {
	
	// If we need to print the value from this class, we should define the value in this class itself
	// we should define using " @Optional " annotation
	
	@Parameters("city")
	
	@Test
	public void test9(@Optional("Bengalore") String city)
	{
		Reporter.log("Test9 : " + city , true);
	}
}
