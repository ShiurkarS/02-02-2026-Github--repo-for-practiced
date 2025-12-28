package Pom_With_Pagefactory_DDF4;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Baseclass {
	
	WebDriver driver;
	
	public void initializebrowser() throws InterruptedException {
		
		 driver=new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			Thread.sleep(5000);
		
	}
	
	

}
