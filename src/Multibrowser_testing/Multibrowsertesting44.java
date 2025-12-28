package Multibrowser_testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Multibrowsertesting44 {
	@Parameters("browsername")
	@Test
	public void M1(String browsername) throws InterruptedException {
		
		WebDriver driver=null;
		
		
		if(browsername.equals("firefox")) {
			
			
			 driver=new FirefoxDriver();
			
			
		}
		else if(browsername.equals("chrome")) {
			
			 driver=new ChromeDriver();
			
			
		}
		else if(browsername.equals("edge")) {
			
			 driver=new EdgeDriver();
			
			
		}
		
		
		
		
	
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}

}
