package Testng;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_assert{
	
	@Test
	public void TC1() {
		
//		SoftAssert soft=new SoftAssert();
//		
//	       boolean Actualtext = true;
//	       
//	       soft.assertFalse(Actualtext,"actualresult is true");
//	       
//	       String actualtest="Shubham";
//	       String Expectedtest="OM";
//	       
//	       Assert.assertEquals(actualtest, Expectedtest,"Both the results are diffrent");
//	       
//	       soft.assertAll();
		
		
		SoftAssert soft=new SoftAssert();
		
		    boolean student = false;
		   soft.assertTrue(student,"Given string student is false");
		   
		   
		   String expectedresult="Shubham";
		   String actualresult="bhaurav";
		   
		   
		   soft.assertNotEquals(expectedresult, actualresult,"Both the results are different");
		   
		   soft.assertAll();
		    
		    
		    
		    
		
	
		
		
	       
	    
	       
	       
	       
	}
}