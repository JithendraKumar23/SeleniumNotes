package day21;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo1 {

	@Test
	public void testA()
	{
		System.out.println("TestA ....");//print only in console
		Reporter.log("TestA *****");//print only  in html report
		Reporter.log("TestA %%%%%",false);//print only in html 
		Reporter.log("TestA %$$$$",true);//print in html and console
	}
}
