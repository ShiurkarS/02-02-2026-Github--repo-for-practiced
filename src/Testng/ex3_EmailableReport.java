package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ex3_EmailableReport{
	
@Test	
public void TC1() 
{
	Reporter.log("Running test case 1",true);
}
@Test	
public void TC2() 
{
	Reporter.log("Running test case 2",true);
}
@Test	
public void TC3() 
{
	Reporter.lo("Running test case 3",true);
}
}