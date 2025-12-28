package Handling_0f_Webtable;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_8getalldata_by_varifing_cell {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for Webtable\\sample2.html");//sample2
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		String expectedresult = "Shubham";
//		
//		String actualresult = "";
//	
//		boolean elementfound = false;
//		
//		
//		
//		
//		
//		
//		
//		int rowsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr")).size();
//		
//		for(int i=1; i<=rowsize; i++) {
//			
//			int columnsize=0;
//			
//			
//			if(i==1) {				
//				 columnsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th")).size();
//		}
//			else {
//				 columnsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td")).size();
//				
//			}
//			
//			
//			for(int j=1; j<=columnsize; j++) {
//			
//			
//                  	if(i==1) {
//				
//                  		actualresult = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th["+j+"]")).getText();
//				}
//			else {
//				
//				actualresult = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td["+j+"]")).getText();
//		}
//                  	
//                  	if(expectedresult.equals(actualresult)) {
//                  		
//                  		elementfound=true;
//                  		
//                  		break;
//                  		
//            }
//                  
//				
//			}
//			
//		System.out.println();
//		
//			
//	
//			
//		}
//		
//		if(elementfound) {
//			
//			System.out.println("elements is found");
//			
//		}
//		else {
//			System.out.println("element is not found");
//		
//		}
		
	
		
		
		
		String expectedtext="Shubham";
		String actualtext= "";
		boolean elementisavailable=true;
		
	    int rowindex = driver.findElements(By.xpath("//table[@border='1']//tr")).size();
	    
		
		for(int i=1; i<=rowindex; i++) {
			
			int columnsize=0;
			
			
			if(i==1) {
				
				columnsize=driver.findElements(By.xpath("//table[@border='1']//tr["+i+"]/th")).size();
				
				
		
			}
			else {
				
				columnsize=driver.findElements(By.xpath("//table[@border='1']//tr["+i+"]/td")).size();
				
			}
			
			for(int j=1; j<=columnsize; j++) {
				
				if(i==1) {
					
					String text = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/th["+j+"]")).getText();
					System.out.print(text+" ");
					
				}
				else {
					
					String text = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/td["+j+"]")).getText();
					System.out.print(text+" ");
					
				}
				
				if(expectedtext.equals(actualtext)) {
					
					elementisavailable=true;
					
					break;
					
					
				}
				
				
			
				
				
			}
			System.out.println();
			
		}
		if(elementisavailable) {
			
			System.out.println("element is available");
			
		}
		else {
			
			System.out.println("element is not available");
		}
		
		
		
		
		
		
     
           
           
           
           
		
	
		
	}

}
