package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Testclass4includeexclude {
	
	
	@Test
	public void TC4() {
		Reporter.log("running test case 4 ");
	}
	@Test
	public void TC5() {
		Reporter.log("running test case 5");
	}
	@Test
	public void TC6() {
		Reporter.log("running test case 6");
	}

}
