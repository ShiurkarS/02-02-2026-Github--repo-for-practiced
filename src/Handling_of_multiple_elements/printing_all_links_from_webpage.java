package Handling_of_multiple_elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class printing_all_links_from_webpage{
	public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();

driver.get("https://www.facebook.com/");
driver.manage().window().maximize();


//List<WebElement> allelements = driver.findElements(By.xpath("//a"));
//
//
//for(WebElement S1:allelements) {
//	
//	
//	System.out.println(S1.getText());




//List<WebElement> alllinks = driver.findElements(By.xpath("//a"));
//
//
//   for(WebElement S1:alllinks) {
//	   
//	   System.out.println(S1.getText());
//	   
//   }






     List<WebElement> alllinks = driver.findElements(By.xpath("//a"));
     
     for(WebElement S11:alllinks) {
    	 
    	 System.out.println(S11.getText());
    	 
     }
     



	
	}
	
}
	
	
		
		
		
		
		
	
