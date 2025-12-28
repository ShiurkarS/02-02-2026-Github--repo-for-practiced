package PRACTICEE;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class POM4B {
	
	
	WebDriver driver;

	
	public void initializebrowser() throws InterruptedException, IOException {
		
		driver=new FirefoxDriver();
		driver.get(POM4U.getTDPF("URL"));
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}
	
	

}
