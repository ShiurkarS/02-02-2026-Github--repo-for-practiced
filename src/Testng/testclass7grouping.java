package Testng;

import org.testng.annotations.Test;

public class testclass7grouping{
	
	@Test(groups = {"LOGIN"})
	public void tc1() {
		
		System.out.println("running 1");
	}
	@Test(groups= {"MAINPAGE"})
	public void tc2() {
		
		System.out.println("running 2");
		
	}
	@Test(groups= {"MAINPAGE"})
	public void tc3() {
		
		System.out.println("running 3");
		
	}
	@Test(groups = {"LOGOUT"})
	public void tc4() {
		
		System.out.println("running 4");
	}

}