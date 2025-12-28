package Testng;

import org.testng.annotations.Test;

public class Sample {
	
    @Test
	public void tc1() {
		
    	System.out.printl("Hi from shubham");
	}
    @Test
    public void tc2() throws InterruptedException {
    	
  
    	
    	System.out.println("Hi from anurag");
    }
    @Test(dependsOnMethods = "tc1")
    public void tc3() {
    	
    	System.out.println("Hi from anuj");
    }

}
