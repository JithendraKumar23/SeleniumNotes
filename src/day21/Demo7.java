package day21;

import java.util.ArrayList;
import java.util.Iterator;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo7 {

	@DataProvider
	public Iterator<String> getData()
	{
		ArrayList<String> user=new ArrayList<String>();
		user.add("Asha");
		user.add("Bindu");
		user.add("Chandana");
		Iterator<String> a = user.iterator(); // for each loop is implemeted in the Iterator , to run all the data we should use this Iterator
		return a;
		
		// return user.toArray();  converts ArrayList<String> to Object[]
	}
	
	@Test(dataProvider = "getData")
	public void createUser(String un)
	{
		Reporter.log("Create User:"+un,true);
	}
}
