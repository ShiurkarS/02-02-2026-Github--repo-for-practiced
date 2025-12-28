package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Dependson{
	@Test(dependsOnMethods = "TC3")
	public void TC1() 
	{
		
		Reporter.log("running test case 1",true);
	}
	@Test
	public void TC2()
	{
		Reporter.log("running test case 2",true);
	}
	@Test
	public void TC3() 
	{
		Reporter.lo("running test case 3",true);
	}
	
}