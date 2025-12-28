package Practice2;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class page5B {
	
	WebDriver driver;
	
	public void initializebrowser() throws InterruptedException, IOException {
		 driver=new ChromeDriver();
			driver.get(page5U.getPFData("URL"));
			Thread.sleep(3000);
		
		
	}

}
