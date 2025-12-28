package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority{
	
	@Test(priority = 4)
	public void TC1() {
		Reporter.log("running test case 1",true);
	}
	@Test(priority = 2)
	public void TC2() {
		Reporter.log("running test case 2",true);
	}
	@Test(priority = 1)
	public void TC3() {
		Reporter.log("running test case 3",true);
	}
	@Test(priority = 0)
	public void TC4() {
		
		Reporter.log("running test case 4",true);
		
	}
	@Test(priority = 3)
	public void TC5() {
		Reporter.log("running test case 5",true);
	}
	
}