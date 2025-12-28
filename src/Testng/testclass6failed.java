package Testng;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class testclass6failed {
	@Test
	public void TC4() {
		Reporter.log("running test case 4");
	}	
	@Test
	public void TC5() {
		Reporter.log("running test case 5");
	}
	@Test
	public void TC6() {
	
		String actualresult="Shubham";
		String expectedresult="Shiurkar";
		Assert.assertEquals(actualresult, expectedresult,"both the values are differeent");
		Reporter.log("running test case 6");
		
		
	}

}
