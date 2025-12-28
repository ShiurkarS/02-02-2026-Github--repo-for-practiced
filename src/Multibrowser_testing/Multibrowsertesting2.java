package Multibrowser_testing;

import java.util.jar.Attributes.Name;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Multibrowsertesting2 {
	@Parameters("browsername")
	@Test
	public void TC1(String browsername) {
		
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
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		
		
	}

}
