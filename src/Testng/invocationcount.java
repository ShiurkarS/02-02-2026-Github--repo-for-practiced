package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class invocationcount{

	
	@Test(invocationCount = 5)
	public void M1() {
		
		System.out.println("gdyuegd");
		
	}
	
}