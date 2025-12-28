package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class enable{
	@Test
	public void TC1() {
		Reporter.log("Running test case 1",true);
	}
	@Test(enabled = false)
	public void TC2() {
		
		Reporter.log("Running test case 2",true);
	}
}