package Handling_0f_Webtable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex1_getRowSizeInTable {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for Webtable\\Table1.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		

//		List<WebElement> rowsize = driver.findElements(By.xpath("//table[@border=\"1\"]//tr"));
//		
//		
//		int value = rowsize.size();
//		
//		
//		System.out.println(value);
		
		
		
		
		
		List<WebElement> trr = driver.findElements(By.xpath("//table[@border='1']//tr"));
		
		
		int value = trr.size();
		
		System.out.println(value);
		
	   
	      
		 
		
		
		
		
	
		
	     
	      
		
		
		
	
		
		
	
		
		
		
		
	}

}
