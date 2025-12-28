package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

import graphql.Assert;

public class Assert_true {
	
	@Test
	public void TC1() {
		
		boolean actualresult=true;
		
		Assert.assertFalse(actualresult,"Given result is true");
	}

}
