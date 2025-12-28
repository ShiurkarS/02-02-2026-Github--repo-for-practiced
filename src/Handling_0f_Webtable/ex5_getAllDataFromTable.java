package Handling_0f_Webtable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex5_getAllDataFromTable {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for Webtable\\sample2.html");//sample2
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		for(int i=1; i<=4; i++) {//for row
//			
//			for(int j=1; j<=3; j++) {//for col
//				
//				if(i==1) {//this condition required for first header
//					
//					
//					String text = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th["+j+"]")).getText();
//					
//					System.out.print(text+" ");
//					
//					
//				}
//				else {//this condition required for all body
//					
//				String text = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td["+j+"]")).getText();
//				
//				System.out.print(text+" ");
//					
//				}
//				
//			}
//			System.out.println();
//			
//			
//}
		
		
		
        
	
		
		
	    for(int i=1; i<=4; i++) {
	    	
	    	for(int j=1; j<=3; j++) {
	    		
	    		if(i==1) {
	    			
	    		 String value = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/th["+j+"]")).getText();
	    		
	    		 System.out.print(value+" ");
	    		
	    		
	    		
	    			
	    		}
	    		else 
	    		{
	    			
	    			String value = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/td["+j+"]")).getText();
	    			
	    			System.out.print(value+" ");
	    		}
	    		
	    	}
	    	
	    	System.out.println();
	    	
	    }
		
		
		
	    
		
		
		
	
	
		
		
		
          		
	}

}
