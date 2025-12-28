 package Testng;

import org.testng.annotations.Test;

public class testclass8grouping{
	
	
	@Test(groups = {"LOGIN"})
	public void tc5() {
		
		System.out.println("running 5");
	}
	@Test(groups= {"LOGIN"})
	public void tc6() {
		
		System.out.println("running 6");
		
	}
	@Test(groups = {"LOGOUT"})
	public void tc7() {
		
		System.out.println("running 7");
	}
	@Test(groups= {"LOGOUT"})
	public void tc8() {
		
		System.out.println("running 8");
	}
	

 }