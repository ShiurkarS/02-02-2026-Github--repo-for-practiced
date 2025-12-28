package Testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_assertnotequals {
	@Test
	public void TC1() {
		
		String actresult="XYZ";
		
		String expectedresult="XYZ";
		
		Assert.assertNotEquals(actresult, expectedresult,"both result are same");
		
	}

}
