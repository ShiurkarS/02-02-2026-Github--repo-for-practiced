package screenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshots2 {
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();

//	   
//	   File src = logo.getScreenshotAs(OutputType.FILE);
//	   File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Screenshot4\\logo.jpg");
//	   FileHandler.copy(src, dest);
		
//		WebElement logo = driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));
//		File src = logo.getScreenshotAs(OutputType.FILE);
//		File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Screenshot4\\logo123456.jpg");
//		FileHandler.copy(src, dest);
		
		
		
		WebElement logo = driver.findElement(By.xpath("//img[@title='Flipkart']"));
		
		File src = logo.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\shubham shiurkar\\Pictures\\Screenshots\\screenshot000999");
		FileHandler.copy(src, dest);
		
		
		
		
		
		
		
		
	 
	   
	   
		
		
		
		
		
		
	   
		
	
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
	     
	    
	    
	    
	}

}
