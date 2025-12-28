package Testng;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import graphql.Assert;

public class public_void_limitations_of_assert_class {
	
	@Test
	public void TC1() {
		
		boolean act=true;
		Assert.assertFalse(act,"failed actual result is true" );
		
		String exp="Shubham";
		String act="Shiurkar";
		assertEquals(exp, act,"both the results are different");
		
	
		
		
	}

}
