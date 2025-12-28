package Handling_0f_Webtable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_9getalldata_by_varifing_cell {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for Webtable\\sample2.html");//sample2
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		String actualtext="";
//		String expectedtext="Shubham";
//		boolean elemetyfound=true;
//		
//		
//		int rowsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr")).size();
//		
//		for(int i=1; i<=rowsize; i++) {
//			
//			int colsize=0;
//			
//			if(i==1) {
//				
//				 colsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th")).size();
//				
//				
//			}
//			else {
//				
//				 colsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td")).size();
//				
//			}
//			
//			
//		
//			for(int j=1; j<=colsize; j++) {
//				
//				
//				
//				
//				
//				if(i==1) {
//					
//					actualtext = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th["+j+"]")).getText();
//					
//				
//					
//					
//				}
//				else {
//					
//					actualtext = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td["+j+"]")).getText();
//					
//					
//				}
//				if(actualtext.equals(expectedtext)) {
//					
//					elemetyfound=true;
//					break;
//					
//					
//					
//				
//					
//				}
//			
//				
//			}
//			System.out.println();
//			
//		}
//		if(elemetyfound) {
//			
//			System.out.println("expectedtext is available");
//			
//		}
//		else {
//			System.out.println("expected text is not available");
//		}
//		
//		
	
	
	     String expectedtext="Shubham";
	     String actualtext="";
	     
	     boolean elementfound = true;
	     
	     
	     
	     
	         int rowno = driver.findElements(By.xpath("//table[@border='1']")).size();
	     
	     for(int i=0; i<=rowno; i++) {
	    	 
	    	 int colsize;
			if(i==0) {
	    		 
	    		  colsize = driver.findElements(By.xpath("//table[@border='1']//tr[i]/th")).size();
	    		 
	    	 }
	    	 else {
	    		 
	    		  colsize = driver.findElements(By.xpath("//table[@border='1']//tr[i]/td")).size();
	    	 }
	    	 
	    	 
	    	 for(int j=1; j<=colsize; j++) {
	    		 
	    		 if(i==1) {
	    			 
	    			 String value = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/th["+j+"]")).getText();
	    			 
	    			 System.out.print(value+" ");
	    			 
	    			 
	    		 }
	    		 else {
	    			 
	    		       String value = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/th["+j+"]")).getText();
	    		       
	    		       System.out.print(value+" ");
	    		 }
	    		 
	    		 if(expectedtext.equals(actualtext)) {
	    			 
	    			 elementfound=true;
	    			 break;
	    			 
	    			 
	    		 }
	    		 
	    	 }
	    	 
	    	 System.out.println();
	    	 
	    	
	     }
	     
	     if(elementfound) {
	    	 
	    	 System.out.println("element is found");
	    	 
	     }
	     else {
	    	 
	    	 System.out.println("element is not found");
	     }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
	

}
