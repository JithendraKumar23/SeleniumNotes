package day21;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo2 {

	@Test
	public void testB()
	{
		System.out.println("TestB ....");//print only in console
		Reporter.log("TestB *****");//print only  in html report
		Reporter.log("TestB %%%%%",false);//print only in html 
		Reporter.log("TestB $$$$$",true);//print in html and console
	}
}
