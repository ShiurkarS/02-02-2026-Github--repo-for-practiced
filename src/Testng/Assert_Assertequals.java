package Testng;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_Assertequals{
	@Test
	public void TC1() {
		
		String acxtualtest="SHUBHAM";
		String expectedtest="ON";
		
		Assert.assertEquals(acxtualtest, expectedtest,"Given strings are different");
		
	}
	
	
	
	
}