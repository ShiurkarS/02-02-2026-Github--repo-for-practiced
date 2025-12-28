package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class invocationcount{
	
    @Test (invocationCount = 5)
	public void TC1() {
		
	Reporter.log("Running test case 1",true);
	}
	
}