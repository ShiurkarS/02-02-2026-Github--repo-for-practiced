package Handling_0f_Webtable;

import java.util.List;

import org.apache.xmlbeans.impl.soap.Text;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_7getlldata_by_varifing_cell {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for Webtable\\sample2.html");//sample2
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
	
//		int rowsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr")).size();
//		
//		for(int i=1; i<=rowsize; i++) {
//			
//			int columnsize=0;
//			if(i==1) {
//				
//				columnsize=driver.findElements(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th")).size();
//				
//				
//			}else {
//				
//				columnsize=driver.findElements(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td")).size();
//				
//			}
//		
//		for(int j=1; j<=columnsize; j++)
//		{
//			
//			if(i==1) {
//				
//				String text = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/th["+j+"]")).getText();
//				
//				System.out.print(text+" ");
//				
//				
//			}
//			else {
//				
//				String text = driver.findElement(By.xpath("//table[@border=\"1\"]//tr["+i+"]/td["+j+"]")).getText();
//				System.out.print(text+" ");
//				
//			}
//			
//		}
//		System.out.println();
//		
//	}
		
		
	
	     
		
		
		int rowsize = driver.findElements(By.xpath("//table[@border='1']//tr")).size();
		
		
		for(int i=1; i<=rowsize; i++) {
			
			
			
			int colsize;
			if(i==1) {
				
				
				colsize=driver.findElements(By.xpath("//table[@border='1']//tr["+i+"]/th")).size();
				
				
			}
			else {
				
				colsize=driver.findElements(By.xpath("//table[@border='1']//tr["+i+"]/td")).size();
				
				
			}
			
			for(int j=1; j<=colsize; j++ ) {
				
				if(i==1) {
					
					String value = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/th["+j+"]")).getText();
					
					System.out.print(value+" ");
					
				}
				else {
					
                       String value = driver.findElement(By.xpath("//table[@border='1']//tr["+i+"]/td["+j+"]")).getText();
					
					System.out.print(value+" ");
					
				}
				
				
				
				
				
			}
			
			System.out.println();
			
			
		}
		
		
		
		
		
		
		
	    
		
		 
	
			
			
			
			
			
			
			
			
		
		
		
		
	
		
	
		
		
		
	}
}

