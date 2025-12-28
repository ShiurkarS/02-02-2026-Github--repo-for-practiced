package I_frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class I_frame1st {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_myfirst");
	    driver.manage().window().maximize();
	    
//	    driver.switchTo().frame("iframeResult");   //by id
//	    
//	    driver.switchTo().frame("iframeResult"); // by name 
//	    
//	    driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='iframeResult']")));   //by xpath
//	    
//	    Thread.sleep(6000);
//   driver.findElement(By.xpath("//button[@type=\"button\"]")).click();
	    
	    
	    driver.switchTo().frame("googlefcInactive");
	    
	    
	    driver.findElement(By.xpath("//a[@id='menuButton']")).click();
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	  
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	        
	    
	    

	    

	   
	}

}
