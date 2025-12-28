package Multibrowser_testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Multibrowsertesting{
	@Parameters("browsername")
	@Test
	public void TC1(String browsername) throws InterruptedException {
		
		WebDriver driver=null;
		
		
		if(browsername.equals("edge")) {
			
			 driver=new EdgeDriver();
			
			
		}
		else if(browsername.equals("chrome")) {
			
			 driver=new ChromeDriver();
			
			
		}
		else if(browsername.equals("firefox")) {
			
			 driver=new FirefoxDriver();
			
			
		}
		
		
	
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
	}
	
}