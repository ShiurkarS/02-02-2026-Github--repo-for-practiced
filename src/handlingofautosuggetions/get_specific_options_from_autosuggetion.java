package handlingofautosuggetions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_specific_options_from_autosuggetion{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("redmi");
		Thread.sleep(3000);
		
//		List<WebElement> allelements = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li//div[@class='wM6W7d']"));
//		
//		String expectedtext="Redmi Xiaomi Note 13 Pro 5G";
//		
//		
//		for(WebElement text:allelements) {
//			
//			String actualtext = text.getText();
//			
//			if(expectedtext.equals(actualtext)) {
//				
//				text.click();
//				
//				break;
//				
//				
//			}
//			
//	}
		
		
	    
	        	 List<WebElement> elements = driver.findElements(By.xpath("(//ul[@jsname='bw4e9b'])[1]//li/div[@class='eIPGRd']"));
	        	 
	        	 
	        	 String expectedtext="Redmi Note 14 Pro 5g";
	        	 
	        	 for(WebElement S11:elements) {
	        		 
	        		String actualtext = S11.getText();
	        		
	        		
	        		if(actualtext.equals(expectedtext)) {
	        			
	        			S11.click();
	        			
	        			break;
	        			
	        			
	        		}
	        		
	        		 
	        	 }
	        	 
	         
	         
	         
	        
	          
		

			   
		   
		
		
		}
	
	
}
