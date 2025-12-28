package Testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_false{
	@Test
	public void TC1() {
		
		boolean actualresult = true;
		Assert.assertFalse(actualresult,"given reslt is true");
		
	}
}