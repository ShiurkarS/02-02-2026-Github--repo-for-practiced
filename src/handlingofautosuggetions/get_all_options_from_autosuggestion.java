package handlingofautosuggetions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_all_options_from_autosuggestion {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
	    driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("redmi");
        Thread.sleep(3000);
	    
//	     List<WebElement> allelements = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li//div[@class='wM6W7d']"));
//	     
//	     
//	     
//	     for(  WebElement text:allelements) {
//	    	 
//	    	 String alltext = text.getText();
//	    	 
//	    	 System.out.println(alltext);
//	    	 
//	    	 
//	     }
    
    
  
    
    
//    List<WebElement> allelements = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]//li"));
//    
//    String expectedtext="redmi note 14";
//    
//    
//    for(WebElement S11:allelements) {
//    	
//    	String actualtext = S11.getText();
//    	
//    	if(expectedtext.equals(actualtext)) {
//    		System.out.println("element is found");
//    		
//    	}
//    	else {
//    		
//    		System.out.println("elements is not found");
//    	}
//    	
//    	
//    }
    
    
    
    
    
    
		
		
		
		
		
		
		
	    
	
		
		
          	
         
		
	    
	    
	    
	    
	    
	    
	    
	    
	    	
	    	
	    }
	    
	    
	
	    	
	    	
	    }
	     
	    
	
	
	

	
