package Multibrowser_testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Multibrowsertesting5 {
	
	
    @Parameters("browsername")
	@Test
	public void m1(String browsername ) throws InterruptedException {
		
		
		
		WebDriver driver=null;
		
		
		if(browsername.equals("chrome")) {
			
			 driver=new ChromeDriver();
			
			
		}
		else if(browsername.equals("edge")) {
			
			 driver=new EdgeDriver();
			
			
		}
		else if(browsername.equals("firefox")) {
			
			 driver=new FirefoxDriver();
			
			
			
			
			
		}
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(3000);
		
	}

}
