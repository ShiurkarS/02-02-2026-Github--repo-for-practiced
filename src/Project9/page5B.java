package Project9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class page5B {
	
	
	WebDriver driver;
	
	public void initializebrowser() throws InterruptedException {
		
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(3000);
		
	}
	
	
}
