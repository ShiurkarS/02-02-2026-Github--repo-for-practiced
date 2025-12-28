package Listbox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex7_getAllOptions_from_Listbox{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
       driver.get("https://www.facebook.com/");
       driver.manage().window().maximize();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("(//a[contains(@role,\"button\")])[2]")).click();
        
        Thread.sleep(2000);
        
//        WebElement months = driver.findElement(By.xpath("//select[contains(@id,'month')]"));
//        
//        Select S=new Select(months);
//        
//    
//        
//        Thread.sleep(2000);
//        
//       List<WebElement> alloptions = S.getOptions();
//       
//       for(WebElement S1:alloptions) {
//    	   
//    	   
//    	   System.out.println(S1.getText());
//    	   
//       }
        
        
        
        WebElement month = driver.findElement(By.xpath("//select[contains(@name,'birthday_month')]"));
//        
//        String text = month.getText();
//        
//        System.out.println(text);
        
//        Select S=new Select(month);
//        List<WebElement> alloptions = S.getOptions();
//        
//        for(WebElement S11:alloptions) {
//        	
//        	System.out.println(S11.getText());
//        }
        
        
        
        
        
        
        
        
        Select S=new Select(month);
        
        List<WebElement> alloptions = S.getOptions();
        
        
        
        for(WebElement S1:alloptions) {
        	
        
        	System.out.println(S1.getText());
        
        }
        
    
      
        
        
        
       
        
        
        
        
        
       
	}
}