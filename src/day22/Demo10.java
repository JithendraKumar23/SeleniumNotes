package day22;

import org.testng.Reporter;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//Refer to " testng7.xml "

public class Demo10 {
	
	// Recieve multiple input from teh XML
	
	@Parameters({"city","Code"}) // We should write it the {} for one or more input ( Here we can recieve one ore more arguments , even the XML has 10 data , we can recieve only one )
	
	@Test
	public void test10(@Optional("Bengalore") String cty ,@Optional("1000") String cde)
	{
		Reporter.log("Test10 : " + cty + cde , true);
	}
}
