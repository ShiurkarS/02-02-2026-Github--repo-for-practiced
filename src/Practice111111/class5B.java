package Practice111111;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class5B {
	
	WebDriver driver;
	
	
	public void initializebrowser() throws InterruptedException {
		
		 driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}

}
