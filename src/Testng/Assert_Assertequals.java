package Testng;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_Assertequals{
	
	
	@Test
	public void M1() {
		
		
		String expected="Shubham";
		String actual="mayur";
		
		
		Assert.assertEquals(expected, actual,"both are same");
		
	}
	
	
	
	
}