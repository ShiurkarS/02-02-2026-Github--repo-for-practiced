package Handling_of_multiple_elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Click_checkboxes {

public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("F:\\HTML practiced\\Checkboxes.html");
	driver.manage().window().maximize();
    Thread.sleep(3000);
    
    
    
//    List<WebElement> allcheckboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
//    
//    for(WebElement S1:allcheckboxes) {
//    	
//    	S1.click();
//    	
//    	Thread.sleep(3000);
//    	
//    }
       
    List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
    
    for(WebElement S11:checkbox) {
    	
    	
    	S11.click();
    	
    	
    	
    }
    
    
    
    
    
    
 
   
    
    
    
    
    
    
}

}
