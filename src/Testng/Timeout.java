package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Timeout {
	@Test(timeOut = 4000)
	public void TC1() throws InterruptedException {
		
		Thread.sleep(6000);
		Reporter.log("running test case 1",true);
		
		
	}

}
