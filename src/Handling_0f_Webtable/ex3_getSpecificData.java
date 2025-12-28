package Handling_0f_Webtable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex3_getSpecificData {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for Webtable\\Table1.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
//       WebElement data = driver.findElement(By.xpath("//table[@border=\"1\"]//tr[3]/td[3]"));
//       
//       String text = data.getText();
//       
//       System.out.println(text);
//       
//       
//       
//       String value = driver.findElement(By.xpath("//table[@border=\"1\"]//tr[1]/th[3]")).getText();
//       
//       
//       System.out.println(value);
		
		
//		 String specificdatafromheader = driver.findElement(By.xpath("//table[@border='1']//tr[1]/th[3]")).getText();
//		
//		
//		System.out.println(specificdatafromheader);
//		
//		
//		 String specificdatafromtable = driver.findElement(By.xpath("//table[@border='1']//tr[3]/td[5]")).getText();
//		
//		
//		System.out.println(specificdatafromtable);
		
		
	
		
		
	  List<WebElement> th = driver.findElements(By.xpath("//table[@border='1']//tr[1]//th[3]"));
	  
	  int value = th.size();
	  
	  System.out.println(value);
	  
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
       
        
        
        
         
		
	}

}
