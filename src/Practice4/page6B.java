package Practice4;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class page6B {
	
	WebDriver driver;
	
	public void initializebrowser() throws InterruptedException, IOException {
		
		 driver=new ChromeDriver();
			driver.get(page6U.getTDD("URL"));
			Thread.sleep(3000);
			
	}

}
